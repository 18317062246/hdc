package com.hdc.entity.dto.request.Building;

import lombok.Data;

@Data
public class GetBuildingByIdRequest {
    /**
     * 栋座ID
     **/
    public Long buildingId;
}