package com.hdc.entity.po.estate;

import java.util.Date;
import java.util.UUID;

/**
 *楼盘关联
 **/
public class EstateMappingPlusIDPo {

    /**
     * 楼盘ID
     **/
    public Integer estateID;


    /**
     * 楼盘code
     **/
    public String estateCode;

    /**
     * 栋座keyid
     **/
    public UUID aPlusID;

    /**
     * 创建日期
     **/
    public Date createTime;

    /**
     * 更新日期
     **/
    public long updateTime;
}
