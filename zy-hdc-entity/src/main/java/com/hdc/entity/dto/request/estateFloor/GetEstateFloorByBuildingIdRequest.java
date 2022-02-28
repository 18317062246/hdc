package com.hdc.entity.dto.request.estateFloor;

import lombok.Data;

/**
*根据BuildingId获取楼层
**/
@Data
public class GetEstateFloorByBuildingIdRequest {
    /**
    *栋座Id
    **/
    public Integer buildingId ;
}
