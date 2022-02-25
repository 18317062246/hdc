package com.hdc.entity.dto.request.EstateFloor;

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
