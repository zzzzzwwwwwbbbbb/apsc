package com.demo.entity.dto;



public class QuarterData {

  private Integer saleYear;

    private Integer saleQuarter;

    private Integer totalSales;

    public Integer getSaleQuarter() {
        return saleQuarter;
    }

    public Integer getSaleYear() {
        return saleYear;
    }

    public void setSaleYear(Integer saleYear) {
        this.saleYear = saleYear;
    }

    public void setSaleQuarter(Integer saleQuarter) {
        this.saleQuarter = saleQuarter;
    }

    public Integer getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(Integer totalSales) {
        this.totalSales = totalSales;
    }
}
