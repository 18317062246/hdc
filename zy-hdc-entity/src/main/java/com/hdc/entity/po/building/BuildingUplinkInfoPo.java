package com.hdc.entity.po.building;

import lombok.Data;

import java.math.BigDecimal;

/**
*栋座表附加工商写字楼信息
**/
@Data
public class BuildingUplinkInfoPo {
    public Long buildingID;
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
     * 标准层高
     **/
    public BigDecimal floorHight;
    /**
     * 标准层面积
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
     * 空调加班费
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
     * 可注册公司
     **/
    public Boolean isRegisterCompany;
    /**
     * 知名公司
     **/
    public String wellKnownCompany;
    /**
     * 空调计量单
     **/
    public String airFeeUnitName;
    /**
     * 注册地址
     **/
    public String registerAddress;
    /**
     * 电梯总数量
     **/
    public String elevatorTotal;
    /**
     * 停车位
     **/
    public String parking;
    /**
     * 开发商
     **/
    public String developer;
    /**
     * 物业公司
     **/
    public String propertyCompany;
    /**
     * 地址
     **/
    public String address;
    /**
     * 停车费
     **/
    public String parkingFee;
    /**
     * 基础设施
     **/
    public String infrastructure;
    /**
     * 配套设施
     **/
    public String supportingFacilities;
    /**
     * 特色介绍
     **/
    public String features;
    /**
     * 迁入时间年
     **/
    public Integer moveInYear;
    /**
     * 迁入时间月
     **/
    public Integer moveInMonth;
    /**
     * 迁入时间日
     **/
    public Integer moveInDay;
}