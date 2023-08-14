package com.centaline.hdc.entity.po.baseInfo;

import lombok.Data;

/**
 * 地图围栏坐标
 **/
@Data
public class MapPointsPo {

    /**
     * 片区ID
     */
    public Integer zoneID;
    /**
     * 板块ID
     **/
    public Integer gscopeID;

    /**
     * 经度
     **/
    public float longitudes;

    /**
     * 纬度
     **/
    public float latitudes;

    /**
     * 经纬度 DB使用
     **/
    public String mapPoints;
}
