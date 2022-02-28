package com.hdc.entity.dto.request.building;

import lombok.Data;

@Data
public class GetBuildingByIdRequest {
    /**
     * 栋座ID
     **/
    public Long buildingId;
}