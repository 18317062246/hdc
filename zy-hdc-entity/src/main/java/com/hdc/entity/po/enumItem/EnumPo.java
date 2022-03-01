package com.hdc.entity.po.enumItem;

import java.util.Date;

/**
*枚举实体 CFG_Enum
**/
public class EnumPo {
    /**
    *枚举类型ID
    **/
    public Integer EnumID ;

    /**
    *枚举英文名
    **/
    public String EnumName ;

    /**
    *枚举名称
    **/
    public String EnumDescription ;

    /**
    *是否在官网显示
    **/
    public Boolean IsShow ;

    /**
    *创建时间（时间戳）
    **/
    public Date CreateTime ;

    /**
    *更新时间（时间戳）
    **/
    public Date UpdateTime ;
}
