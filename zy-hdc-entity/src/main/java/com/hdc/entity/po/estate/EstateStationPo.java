package com.hdc.entity.po.estate;

import lombok.Data;

import java.util.Date;

/**
 *楼盘对应地铁站实体
 **/
@Data
public class EstateStationPo {

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 线路id
     **/
    public Integer lineID;

    /**
     * 线路名称
     **/
    public String lineName;

    /**
     * 地铁站id
     **/
    public Integer stationID;

    /**
     * 地铁站点名称
     **/
    public String stationName;

    /**
     * 创建时间
     **/
    public Date createTime;

    /**
     * 更新时间
     **/
    public Date updateTime;
}