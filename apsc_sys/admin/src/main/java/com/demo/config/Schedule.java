package com.demo.config;


import com.demo.utils.DateUtil;
import com.demo.utils.JdbcUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;
import java.sql.Date;
import java.time.LocalDate;
import java.util.Map;

@Component
@EnableScheduling
public class Schedule {

    private static final Logger logger= LoggerFactory.getLogger(Schedule.class);

    @Autowired
    private JdbcUtils jdbcUtils;

    @Value("${project.folder}")
    private String resourcePath;

    /**
     * 定时备份数据库信息
     */
    @Scheduled(cron = "0 58 17 * * ?")
    public void backUpDataBase() {
        logger.info("======执行定时器:定时备份数据库=======");
        String backUpPath = resourcePath+"/sql/" + Date.valueOf(LocalDate.now());
        File backUpFile = new File(backUpPath);
        if (!backUpFile.exists()) {
            backUpFile.mkdirs();
        }
        File dataFile = new File(backUpPath+"/apscsys"+System.currentTimeMillis()+".sql");
        //拼接cmd命令
        StringBuffer sb = new StringBuffer();
        Map<String, String> dbInfo = jdbcUtils.getDBInfo();
        sb.append("mysqldump");
        sb.append(" -u"+dbInfo.get("userName"));
        sb.append(" -p"+dbInfo.get("passWord"));
        sb.append(" "+ dbInfo.get("dbName") +" > ");
        sb.append(dataFile);
        logger.info("======数据库备份cmd命令为："+sb.toString()+"=======");
        try {
            Process exec = Runtime.getRuntime().exec("cmd /c"+sb.toString());
            if (exec.waitFor() == 0){
                logger.info("======数据库备份成功，路径为："+dataFile+"=======");
            }
        } catch (Exception e) {
            logger.info("======数据库备份失败，异常为："+e.getMessage()+"=======");
        }
    }
}
