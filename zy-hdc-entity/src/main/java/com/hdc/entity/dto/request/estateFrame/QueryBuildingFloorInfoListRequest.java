package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

@Data
public class QueryBuildingFloorInfoListRequest {
    private Integer pageIndex;
    private Integer pageSize;
    private Integer buildingID;
}
