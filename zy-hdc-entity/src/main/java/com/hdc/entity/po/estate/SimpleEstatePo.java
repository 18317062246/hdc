package com.hdc.entity.po.estate;

import lombok.Data;

/**
*楼盘实体
**/
@Data
public class SimpleEstatePo {
    /**
     * 楼盘id
     **/
    public Integer estateID;
    /**
     * 楼盘类型
     **/
    public Integer estateType;
    /**
     * 楼盘名称
     **/
    public String estateName;
    /**
     * 父楼盘ID
     **/
    public Integer parentEstateID;
    /**
     * 是否大楼盘
     **/
    public Boolean isBigEstate = false;
}