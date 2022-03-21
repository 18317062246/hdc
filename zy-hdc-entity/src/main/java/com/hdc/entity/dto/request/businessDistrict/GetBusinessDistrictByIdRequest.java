package com.hdc.entity.dto.request.businessDistrict;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 业务行政区id查询
 * */
@Data
public class GetBusinessDistrictByIdRequest {
    @ApiModelProperty(value = "业务片区id", required = true)
    public Integer businessDistrictId;
}
