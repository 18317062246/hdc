package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

@Data
public class QueryHouseTypeImageListRequest {
    public Integer estateId;

    private String houseTypeName;

    private String roomtype;
}
