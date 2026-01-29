package com.demo.entity.enums;

public enum PayTypeEnum {
    UN(0, "未支付"), PAYED(1, "完成支付");
    private Integer type;
    private String desc;

    PayTypeEnum(Integer type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public static PayTypeEnum getTypeByType(Integer type) {

        if (null == type) {
            return null;
        }
        for ( PayTypeEnum item :  PayTypeEnum.values()) {
            if (item.getType().equals(type)) {
                return item;
            }
        }
        return null;
    }
}
