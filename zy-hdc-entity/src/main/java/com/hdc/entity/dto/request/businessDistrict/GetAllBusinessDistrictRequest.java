package com.hdc.entity.dto.request.businessDistrict;

import lombok.Data;

/**
 * 搜索片区
 * */
@Data
public class GetAllBusinessDistrictRequest {

    /**
     * 片区名字匹配
     */
    public String businessDistrictName;
    /**
     * 行政区id
     */
    public Integer businessDistrictID;
}
