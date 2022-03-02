package com.hdc.entity.po.building;

import lombok.Data;

import java.util.Date;
import java.util.UUID;

/**
 * 栋座映射表
 * */
@Data
public class ORMBuildingID {

    /**
     * 栋座ID
     */
    public Long buildingID;


    /**
     * 栋座code
     */
    public String buildingCode;

    /**
     * 栋座keyid
     */
    public UUID aPlusID;

    /**
     * 创建日期
     */
    public Date createTime;

    /**
     * 更新日期
     */
    public Date updateTime;
}
