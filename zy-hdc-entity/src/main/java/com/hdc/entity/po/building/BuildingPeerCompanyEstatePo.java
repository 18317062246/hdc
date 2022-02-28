package com.hdc.entity.po.building;

import lombok.Data;

/**
 *栋座实体
 **/
@Data
public class BuildingPeerCompanyEstatePo {
    /**
     * 栋座id
     **/
    public long buildingID;

    /**
     * 端口枚举项id
     **/
    public int enumItemID;

    /**
     * 端口值
     **/
    public String eerEstate;
}