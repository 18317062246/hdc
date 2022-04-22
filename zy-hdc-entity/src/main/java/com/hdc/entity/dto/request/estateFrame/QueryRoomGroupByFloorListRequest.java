package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

@Data
public class QueryRoomGroupByFloorListRequest {
    private Integer pageIndex;
    private Integer pageSize;
    private Integer buildingID;
}
