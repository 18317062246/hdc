package com.hdc.entity.po.baseInfo;

import lombok.Data;

/**
*板块实体
**/
@Data
public class GscopePo {

    /**
    *板块ID
    **/
    public Integer GscopeID ;

    /**
    *行政区ID
    **/
    public Integer DistrictID ;

    /**
    *行政区名字
    **/
    public String DistrictName ;

    /**
    *板块名字
    **/
    public String GscopeName ;

    /**
    *经度
    **/
    public Float Longitudes ;

    /**
    *纬度
    **/
    public Float Latitudes ;

    /**
    *顺序
    **/
    public Integer Sequence ;

    /**
    *是否官网显示
    **/
    public Boolean ShowInWeb ;

    /**
    *创建时间（时间戳）
    **/
    public Long CreateTime ;

    /**
    *更新时间（时间戳）
    **/
    public Long UpdateTime ;
}