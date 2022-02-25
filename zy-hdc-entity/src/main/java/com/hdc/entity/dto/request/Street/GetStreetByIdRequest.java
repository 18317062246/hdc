package com.hdc.entity.dto.request.Street;

import lombok.Data;

/**
*根据Id获取街道信息
**/
@Data
public class GetStreetByIdRequest {
    /**
     * 街道Id
     **/
    public Integer streetId;
}