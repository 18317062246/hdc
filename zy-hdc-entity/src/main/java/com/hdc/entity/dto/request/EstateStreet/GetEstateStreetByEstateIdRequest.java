package com.hdc.entity.dto.request.EstateStreet;

import lombok.Data;

/**
*根据EstateId获取小区街道信息
**/
@Data
public class GetEstateStreetByEstateIdRequest {
    /**
     * 小区Id
     **/
    public Integer estateId;
}
