package com.hdc.entity.po.BaseInfo;

import lombok.Data;

import java.util.Date;

/**
 * 栋座和街道关系表
 * */
@Data
public class BuildingStreetPo {
    public int id;
    public long estateID;
    public long buildingID;
    public int streetID;
    /**
     * 街道号从
     * */
    public String streetNoFrom;
    /**
     * 街道号到
     * */
    public String streetNoTo;
    public Boolean isPrimary;
    public int sequence;
    /**
     * 创建时间(时间戳)
     * */
    public Date createTime;

    /**
     * 更新时间(时间戳)
     * */
    public Date updateTime;
    public boolean isDelete;
}
