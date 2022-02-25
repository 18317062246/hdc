package com.hdc.entity.dto.request.BuildingStreet;

import lombok.Data;

/**
 * 根据BuildingId获取栋座街道信息
 * */
@Data
public class GetBuildingStreetByBuildingIdRequest {
    /**
     * 栋座Id
     * */
    public Integer buildingId;
}
