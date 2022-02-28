package com.hdc.entity.po.estate;

import lombok.Data;

import java.util.Date;

/**
*学校对应楼盘实体
**/
@Data
public class EstateSchoolPo {

    /**
     * 学校id
     **/
    public Integer schoolID;

    /**
     * 学校名称
     **/
    public String schoolName;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 楼盘名称
     **/
    public String estateName;

    /**
     * 创建时间(时间戳)
     **/
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    public Date updateTime;
}