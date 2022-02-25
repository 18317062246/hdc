package com.hdc.entity.po.BaseInfo;

import lombok.Data;

import java.util.Date;

/**
 * 行政区实体
 * */
@Data
public class DistrictPo {
    /**
     * 行政区id
     */
    public int DistrictID;

    /**
     * 行政区名字
     */
    public String DistrictName;

    /**
     * 经度
     */
    public float Longitudes;

    /**
     * 纬度
     */
    public float Latitudes;

    /**
     * 顺序
     */
    public int Sequence;

    /**
     * 是否官网显示
     */
    public boolean ShowInWeb;

    /**
     * 创建时间
     */
    public Date CreateTime;

    /**
     * 更新时间
     */
    public Date UpdateTime;
}
