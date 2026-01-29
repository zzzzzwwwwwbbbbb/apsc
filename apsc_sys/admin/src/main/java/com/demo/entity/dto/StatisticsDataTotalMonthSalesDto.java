package com.demo.entity.dto;


import java.util.List;

public class StatisticsDataTotalMonthSalesDto {

    private List<String> dateList; //12个月

    private List<StatisticsDataDto> listData; //每个季度的数据

    public List<String> getDateList() {
        return dateList;
    }

    public void setDateList(List<String> dateList) {
        this.dateList = dateList;
    }

    public List<StatisticsDataDto> getListData() {
        return listData;
    }

    public void setListData(List<StatisticsDataDto> listData) {
        this.listData = listData;
    }
}
