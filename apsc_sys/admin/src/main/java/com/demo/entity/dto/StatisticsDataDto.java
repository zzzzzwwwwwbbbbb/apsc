package com.demo.entity.dto;

import java.util.List;

public class StatisticsDataDto {
    
    private String statisticsName;

    private List<MonthData> listData;

    private List<WeekData> weekData;

    private List<Integer> numberList;

    public String getStatisticsName() {
        return statisticsName;
    }

    public void setStatisticsName(String statisticsName) {
        this.statisticsName = statisticsName;
    }

    public List<MonthData> getListData() {
        return listData;
    }

    public void setListData(List<MonthData> listData) {
        this.listData = listData;
    }

    public List<Integer> getNumberList() {
        return numberList;
    }

    public List<WeekData> getWeekData() {
        return weekData;
    }

    public void setWeekData(List<WeekData> weekData) {
        this.weekData = weekData;
    }

    public void setNumberList(List<Integer> numberList) {
        this.numberList = numberList;
    }
}
