package com.hdc.entity.dto.request.buildingFloor;

import lombok.Data;

/**
 * 获取栋座楼层信息
 * */
@Data
public class GetBuildingFloorByFloorIdRequest {

    /**
     * 楼层ID
     * */
    public  Integer floorId;
}
