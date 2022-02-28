package com.hdc.entity.po.estate;

import lombok.Data;

import java.util.Date;

/**
*楼盘和街道关系表
**/
@Data
public class EstateStreetPo {
    public Integer id;
    public Integer estateID;
    public Integer streetID;
    public String streetNoFrom;
    public String streetNoTo;
    public Boolean isPrimary;
    public Integer sequence;
    /**
     * 创建时间(时间戳)
     **/
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    public Date updateTime;
    public Boolean isDelete;
}