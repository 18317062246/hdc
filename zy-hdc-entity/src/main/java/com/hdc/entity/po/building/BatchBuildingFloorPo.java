package com.hdc.entity.po.building;

import lombok.Data;

/**
 *栋座实体
 **/
@Data
public class BatchBuildingFloorPo {
    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 总层数
     **/
    public Integer totalFloors;
}