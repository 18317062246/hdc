package com.hdc.entity.dto.request.District;

import lombok.Data;

/**
 * 根据行政区ID和城市ID查找行政区信息
 * */
@Data
public class GetDistrictByIdRequest {
    /**
     * 行政区ID
     * */
    public Integer districtId;
}
