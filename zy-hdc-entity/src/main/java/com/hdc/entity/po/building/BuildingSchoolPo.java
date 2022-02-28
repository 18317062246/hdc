package com.hdc.entity.po.building;

import lombok.Data;

import java.util.Date;

/**
 *栋座实体
 **/
@Data
public class BuildingSchoolPo {
    /**
     * 学校id
     **/
    public int schoolID;

    /**
     * 学校名称
     **/
    public String schoolName;

    /**
     * 栋座id
     **/
    public int buildingID;
    /**
     * 栋座名称
     **/
    public String buildingName;

    /**
     * 创建时间
     **/
    public long createTime;

    /**
     * 更新时间
     **/
    public Date updateTime;
}