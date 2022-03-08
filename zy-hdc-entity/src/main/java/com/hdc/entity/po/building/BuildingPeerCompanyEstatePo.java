package com.hdc.entity.po.building;

import lombok.Data;

/**
 *栋座端口映射
 **/
@Data
public class BuildingPeerCompanyEstatePo {
    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 端口枚举项id
     **/
    public Integer enumItemID;

    /**
     * 端口值
     **/
    public String peerEstate;
}