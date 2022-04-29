package com.hdc.entity.dto.request.businessDistrict;

import lombok.Data;

/**
 * 业务行政区
 * */
@Data
public class GetAllBusinessDistrictRequest {

    /**
     * 业务行政区名字
     */
    public String businessDistrictName;
    /**
     * 行政区id
     */
    public Integer businessDistrictID;
    /**
     * 城市ID
     */
    public  Integer cityID;
}
