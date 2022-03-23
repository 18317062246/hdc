package com.hdc.entity.dto.request.buildingFloor;

import lombok.Data;

/**
 * 获取栋座楼层列表
 * */
@Data
public class GetBuildingFloorByBuildingIdRequest {

    /**
     * 栋座ID
     * */
    public  Long buildingId;
}
