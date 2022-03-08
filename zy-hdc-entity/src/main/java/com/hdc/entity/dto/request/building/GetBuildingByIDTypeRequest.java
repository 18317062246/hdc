package com.hdc.entity.dto.request.building;

import lombok.Data;

@Data
public class GetBuildingByIDTypeRequest {
    /**
     * 获取id类型 Estate,Building,House
     **/
    public String idType;
}
