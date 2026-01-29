package com.demo.controller;

import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.vo.ResponseVO;
import com.demo.service.StatisticsDataService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;


@RestController("indexController")
@RequestMapping("/index")
public class IndexController extends ABaseController{


    @Resource
    private StatisticsDataService statisticsDataService;

    /**
     * 获取季度销售总额
     * @return
     */
    @RequestMapping("/getTotalQuarterlySales")
    public ResponseVO getTotalQuarterlySales(Integer year, HttpSession session) {
        SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);

        return getSuccessResponseVO(statisticsDataService.getTotalQuarterlySales(year,userAdminFromSession.getUserId()));
    }

    /**
     * 获取月度销售总额
     * @return
     */
    @RequestMapping("/getMonthSales")
    public ResponseVO getMonthSales(Integer year,HttpSession session) {
        SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
        return getSuccessResponseVO(statisticsDataService.getMonthSales(year,userAdminFromSession.getUserId()));
    }

    @RequestMapping("/getWeekSales")
    public ResponseVO getWeekSales(Integer year,Integer categoryId,HttpSession session) {
        SessionUserAdminDto userAdminFromSession = getUserAdminFromSession(session);
        return getSuccessResponseVO(statisticsDataService.getWeekSales(year,categoryId,userAdminFromSession.getUserId()));
    }

}
