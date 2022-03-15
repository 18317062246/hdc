package com.hdc.entity.dto.request.businessDistrict;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 根据业务片区id查询业务地理片区信息
 * */
@Data
public class GetBusinessDistrictByIdRequest {
    @ApiModelProperty(value = "业务片区id", required = true)
    public Integer businessDistrictId;
}
