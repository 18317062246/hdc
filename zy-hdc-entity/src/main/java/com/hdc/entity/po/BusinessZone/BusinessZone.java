package com.hdc.entity.po.BusinessZone;

import lombok.Data;

import java.util.Date;

/**
 * 片区实体 Table GEO_BusinessZone
 * */
@Data
public class BusinessZone {
    /// <summary>
    /// 营业片区ID
    /// </summary>
    public int zoneID;

    /// <summary>
    /// 片区名称
    /// </summary>
    public String zoneName;

    /// <summary>
    /// 片区名字全拼
    /// </summary>
    public String fullPY;

    /// <summary>
    /// 片区名字拼音首字母
    /// </summary>
    public String firstPY;

    /// <summary>
    /// 城市id
    /// </summary>
    public int cityID;

    /// <summary>
    /// 城市名称
    /// </summary>
    public String cityName;

    /// <summary>
    /// 行政区id
    /// </summary>
    public int businessDistrictID;

    /// <summary>
    /// 行政区名称
    /// </summary>
    public String districtName;

    /// <summary>
    /// 顺序
    /// </summary>
    public int sequence;

    /// <summary>
    /// 是否标记删除
    /// </summary>
    public Boolean isDelete;

    /// <summary>
    /// 创建时间
    /// </summary>
    public Date createTime;

    /// <summary>
    /// 更新用户工号
    /// </summary>
    public String userNo;

    /// <summary>
    /// 更新用户名
    /// </summary>
    public String userName;

    /// <summary>
    /// 更新时间
    /// </summary>
    public Date updateTime;
}
