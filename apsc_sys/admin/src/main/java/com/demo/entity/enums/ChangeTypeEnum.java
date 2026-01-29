package com.demo.entity.enums;

public enum ChangeTypeEnum {
    IN(0, "购买"), OUT(1, "消耗");
    private Integer type;
    private String desc;

    ChangeTypeEnum(Integer type, String desc) {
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

    public static ChangeTypeEnum getTypeByType(Integer type) {

        if (null == type) {
            return null;
        }
        for ( ChangeTypeEnum item :  ChangeTypeEnum.values()) {
            if (item.getType().equals(type)) {
                return item;
            }
        }
        return null;
    }
}
