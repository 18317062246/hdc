package com.hdc.entity.dto.request.House;

import lombok.Data;

/**
*根据栋座id获取所有房源单元名
**/
@Data
public class GetUnitNamesByBuildingIdRequest {
    /**
     * 栋座id
     **/
    public Long buildingId;
}