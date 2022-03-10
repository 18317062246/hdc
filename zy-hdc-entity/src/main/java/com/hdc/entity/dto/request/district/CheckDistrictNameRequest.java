package com.hdc.entity.dto.request.district;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 检查行政区名字是否存在
 * */
@Data
public class CheckDistrictNameRequest {

    @ApiModelProperty(value = "行政区名",required = true)
    public String districtName;

    /**
    *行政区id
    **/
    public Integer districtId;

    /**
     *城市id
     **/
    public Integer cityId;
}
