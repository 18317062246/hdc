package com.hdc.entity.dto.request.Street;

import lombok.Data;

/**
*根据街道Id删除街道
**/
@Data
public class DeleteStreetByIdRequest {
    /**
     * 街道Id
     **/
    public Integer streetId;
}
