package com.demo.service;

import com.demo.entity.dto.StatisticsDataTotalMonthSalesDto;
import com.demo.entity.dto.StatisticsDataTotalQuarterSalesDto;
import org.springframework.stereotype.Service;

public interface StatisticsDataService {
    /**
     * 获取季度销售总额
     * @return
     */
    StatisticsDataTotalQuarterSalesDto getTotalQuarterlySales(Integer year,Integer createId);


    /**
     * 获取月份销售
     * @param year
     * @return
     */
    StatisticsDataTotalMonthSalesDto getMonthSales(Integer year,Integer createId);

    StatisticsDataTotalMonthSalesDto getWeekSales(Integer year,Integer categoryId,Integer createId);
}
