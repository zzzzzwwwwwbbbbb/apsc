package com.demo.entity.dto;

import java.util.List;


public class StatisticsDataTotalQuarterSalesDto {

    private List<String> dateList; //季度名称

    private List<Integer> listData; //每个季度的数据

    public List<String> getDateList() {
        return dateList;
    }

    public void setDateList(List<String> dateList) {
        this.dateList = dateList;
    }

    public List<Integer> getListData() {
        return listData;
    }

    public void setListData(List<Integer> listData) {
        this.listData = listData;
    }
}
