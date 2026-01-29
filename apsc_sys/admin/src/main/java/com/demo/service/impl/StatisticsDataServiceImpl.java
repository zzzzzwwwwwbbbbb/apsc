package com.demo.service.impl;

import com.demo.entity.dto.*;
import com.demo.entity.pojo.Category;
import com.demo.entity.pojo.PurchaseRecords;
import com.demo.entity.query.CategoryQuery;
import com.demo.entity.query.PurchaseRecordsQuery;
import com.demo.mappers.CategoryMapper;
import com.demo.mappers.PurchaseRecordsMapper;
import com.demo.service.StatisticsDataService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.WeekFields;
import java.util.*;


@Service
public class StatisticsDataServiceImpl implements StatisticsDataService {

    @Resource
    private PurchaseRecordsMapper<PurchaseRecords, PurchaseRecordsQuery> purchaseRecordsMapper;

    @Resource
    private CategoryMapper<Category, CategoryQuery> categoryMapper;

    /**
     * 获取季度销售总额
     *
     * @return
     */
    @Override
    public StatisticsDataTotalQuarterSalesDto getTotalQuarterlySales(Integer year,Integer createId) {
        List<String> quarters = getQuarters();

        Date d = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(d);
        int y = c.get(Calendar.YEAR);
        if (year == null) {
            year = y;
        }
        List<QuarterData> quarterDataList = purchaseRecordsMapper.selectQuarterSales(year,createId);
        StatisticsDataTotalQuarterSalesDto quarterSalesDto = new StatisticsDataTotalQuarterSalesDto();
        quarterSalesDto.setDateList(quarters);
        int[] data = new int[10];
        for (QuarterData quarterData : quarterDataList) {
            data[quarterData.getSaleQuarter()] = quarterData.getTotalSales();
        }
        ArrayList<Integer> datas = new ArrayList<>();
        if (quarterDataList.size() == 0) {
            for (int i = 0; i < 4; i++) {
                datas.add(0);
            }
        } else {
            for (int i = 0; i < 4; i++) {
                if (data[i + 1] != 0) {
                    datas.add(data[i + 1]);
                } else {
                    datas.add(0);
                }
            }
        }
        //只有四个季度的数据
        quarterSalesDto.setListData(datas);
        return quarterSalesDto;
    }

    /**
     * 获取不同分类的月份数据
     *
     * @param year
     * @return
     */
    @Override
    public StatisticsDataTotalMonthSalesDto getMonthSales(Integer year,Integer createId) {
        Date d = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(d);
        int y = c.get(Calendar.YEAR);
        if (year == null) {
            year = y;
        }
        //获取约分数据局
        List<String> months = getMonths(year);

        StatisticsDataTotalMonthSalesDto monthSalesDto = new StatisticsDataTotalMonthSalesDto();
        monthSalesDto.setDateList(months);

        List<StatisticsDataDto> dataDtos = this.purchaseRecordsMapper.selectMonthSales(year,createId);

        for (StatisticsDataDto statisticsDataDto : dataDtos) {//不同分类
            int[] data = new int[13];
            for (MonthData monthData : statisticsDataDto.getListData()) {
                data[monthData.getMonth()] = monthData.getTotalSales();//每月数量
            }
            ArrayList<Integer> numberList = new ArrayList<>();
            for (int i = 0; i < 12; i++) {
                if (data[i + 1] != 0) {
                    numberList.add(data[i + 1]);
                } else {
                    numberList.add(0);
                }
            }
            statisticsDataDto.setNumberList(numberList);
        }

        //如果查询不到数据
//        if (dataDtos.size() == 0) {
//            StatisticsDataDto statisticsDataDto = new StatisticsDataDto();
//            ArrayList<Integer> numberList = new ArrayList<>();
//            for (int i = 0; i < 12; i++) {
//                numberList.add(0);
//            }
//            statisticsDataDto.setNumberList(numberList);
//            dataDtos.add(statisticsDataDto);
//        }
        monthSalesDto.setListData(dataDtos);
        return monthSalesDto;
    }


    @Override
    public StatisticsDataTotalMonthSalesDto getWeekSales(Integer year,Integer categoryId,Integer createId) {
        StatisticsDataTotalMonthSalesDto salesDto = new StatisticsDataTotalMonthSalesDto();
        Date d = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(d);
        int y = c.get(Calendar.YEAR);
        if (year == null) {
            year = y;
        }
        List<String> weeks = getWeeks(year);
        salesDto.setDateList(weeks);
        CategoryQuery categoryQuery = new CategoryQuery();
        List<Category> list = this.categoryMapper.selectList(categoryQuery);
        String categoryName=null;
        if(categoryId==null&&list.size()!=0){
            categoryName=list.get(0).getCategoryName();
        }
        if(categoryId!=null){
            Category categoryDB = this.categoryMapper.selectByCategoryId(categoryId);
            categoryName=categoryDB.getCategoryName();
        }
        //默认获取第一种分
        List<StatisticsDataDto> dataDtos= purchaseRecordsMapper.selectWeekSale(year,categoryName,createId);
        Integer weekNum=weeks.size();
        for (StatisticsDataDto statisticsDataDto : dataDtos) {//不同分类
            int[] data = new int[weekNum+1];
            for (WeekData weekData : statisticsDataDto.getWeekData()) {
                data[weekData.getWeek()] = weekData.getTotalSales();//每月数量
            }
            ArrayList<Integer> numberList = new ArrayList<>();
            for (int i = 0; i <weekNum ; i++) {
                if (data[i + 1] != 0) {
                    numberList.add(data[i + 1]);
                } else {
                    numberList.add(0);
                }
            }
            statisticsDataDto.setNumberList(numberList);
        }

        salesDto.setListData(dataDtos);

        return salesDto;
    }

    private List<String> getQuarters() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("第一季度");
        arrayList.add("第二季度");
        arrayList.add("第三季度");
        arrayList.add("第四季度");
        return arrayList;
    }

    private static List<String> getMonths(int year) {
        List<String> months = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();

        // 设置起始年份
        calendar.set(Calendar.YEAR, year); // 假设我们想要2023年的月份
        // 获取每个月的第一天
        for (int month = Calendar.JANUARY; month <= Calendar.DECEMBER; month++) {
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, 1); // 设置为每个月的第一天

            String monthName = calendar.getTime().toString().substring(4, 7); // 提取月份名称
            months.add(monthName);
        }
        return months;
    }

//    public static void main(String[] args) {
//        int year = 2024;
//        List<String> weeks = getWeeks(year);
//
//        for (String week : weeks) {
//            System.out.println("Week starts: " + week);
//        }
//    }

    private static List<String>  getWeeks(int year){
        List<String> weeks = new ArrayList<>();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        WeekFields weekFields = WeekFields.of(Locale.getDefault());

        // 获取一年的第一天
        LocalDate firstDayOfYear = LocalDate.of(year, 1, 1);

        // 获取一周的开始日期
        LocalDate firstDayOfWeek = getFirstDayOfWeek(firstDayOfYear);

        while (firstDayOfWeek.getYear() == year) {
            // 获取一周的开始和结束日期
            LocalDate startOfWeek = firstDayOfWeek;
            LocalDate endOfWeek = firstDayOfWeek.plusDays(6);

            // 添加格式化后的日期
            String startOfWeekStr = startOfWeek.format(formatter);
            String endOfWeekStr = endOfWeek.format(formatter);

            weeks.add(startOfWeekStr);
            // 移动到下一周
            firstDayOfWeek = firstDayOfWeek.plusWeeks(1);
        }

        return weeks;
    }
    private static LocalDate getFirstDayOfWeek(LocalDate date) {
        // 假设一周的第一天是周一
        int dayOfWeek = date.getDayOfWeek().getValue();
        if (dayOfWeek == 1) { // 如果是周一，则不需要调整
            return date;
        } else {
            // 否则，减去当前日期与周一之间的天数
            return date.minusDays(dayOfWeek - 1);
        }
    }
}
