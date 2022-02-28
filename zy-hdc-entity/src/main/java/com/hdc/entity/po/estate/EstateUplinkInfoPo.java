package com.hdc.entity.po.estate;

import lombok.Data;

import java.math.BigDecimal;

/**
*楼盘表附加工商写字楼信息 楼层表
**/
@Data
public class EstateUplinkInfoPo {
    public Integer estateID;
    /**
     * 总层
     **/
    public Integer totalFloors;
    /**
     * 低层从
     **/
    public Integer floorLowFrom;
    /**
     * 低层到
     **/
    public Integer floorLowTo;
    /**
     * 中层从
     **/
    public Integer floorMidFrom;
    /**
     * 中层到
     **/
    public Integer floorMidTo;
    /**
     * 高层从
     **/
    public Integer floorHighFrom;
    /**
     * 高层到
     **/
    public Integer floorHighTo;
    /**
     * 物业等级
     **/
    public Integer propertyLevel;
    /**
     * 商业总层
     **/
    public Integer businessFloorAll;
    /**
     * 标准层高
     **/
    public BigDecimal floorHight;
    /**
     * 标准层面积OLUMN
     **/
    public BigDecimal floorArea;
    /**
     * 实用率
     **/
    public BigDecimal areaNetRate;
    /**
     * 大厦布局
     **/
    public String layout;
    /**
     * 外墙
     **/
    public String wallOut;
    /**
     * 电梯品牌
     **/
    public String elevatorBrand;
    /**
     * 空调系统
     **/
    public String airConditioning;
    /**
     * 空调计费方
     **/
    public String airFeeType;
    /**
     * 空调费
     **/
    public BigDecimal airFee;
    /**
     * 空调加班费OLUMN
     **/
    public String airOverTimeFee;
    /**
     * 空调类型
     **/
    public Integer airConditioningType;
    /**
     * 空调开放时
     **/
    public String airConditioningOpenTime;
    /**
     * 网络
     **/
    public String network;
    /**
     * 可注册公司OLUMN
     **/
    public Boolean isRegisterCompany;
    /**
     * 知名公司
     **/
    public String wellKnownCompany;
    /**
     * 通信设施
     **/
    public String communication;
    /**
     * 空调计量单
     **/
    public String airFeeUnitName;
}
