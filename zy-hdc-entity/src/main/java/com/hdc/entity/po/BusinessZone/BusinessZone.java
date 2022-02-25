package com.hdc.entity.po.BusinessZone;

import lombok.Data;

import java.util.Date;

/**
 * 片区实体 Table GEO_BusinessZone
 * */
@Data
public class BusinessZone {
    /**
     * 营业片区ID
     */
    public int zoneID;

    /**
     * 片区名称
     */
    public String zoneName;

    /**
     * 片区名字全拼
     */
    public String fullPY;

    /**
     * 片区名字拼音首字母
     */
    public String firstPY;

    /**
     * 城市id
     */
    public int cityID;

    /**
     * 城市名称
     */
    public String cityName;

    /**
     * 行政区id
     */
    public int businessDistrictID;

    /**
     * 行政区名称
     */
    public String districtName;

    /**
     * 顺序
     */
    public int sequence;

    /**
     * 是否标记删除
     */
    public Boolean isDelete;

    /**
     * 创建时间
     */
    public Date createTime;

    /**
     * 更新用户工号
     */
    public String userNo;
    /**
     * 更新用户名
     */
    public String userName;
    /**
     * 更新时间
     */
    public Date updateTime;
}
