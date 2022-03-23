package com.hdc.entity.dto.request.buildingFloor;

import lombok.Data;


/**
 * 删除楼层栋座信息
 * */
@Data
public class CheckBuildingFloorRequest {

    /**
     * 栋座ID
     */
    public Long buildingID;
    /**
     * 楼层名称
     */
    public String floorName;
}
