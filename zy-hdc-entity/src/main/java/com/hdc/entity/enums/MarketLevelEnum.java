package com.hdc.entity.enums;
/**
 * 市场级别
 * */
public enum MarketLevelEnum {

    XinFang(2),
    ErShoufang(3);

    private Integer value;


    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }


    MarketLevelEnum(Integer value) {
        this.value = value;
    }

}
