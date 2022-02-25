package com.hdc.entity.dto.request.District;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 检查行政区名字是否存在
 * */
@Data
public class CheckDistrictNameRequest {

    @ApiModelProperty(value = "行政区名",required = true)
    public String districtName;

    /// <summary>
    /// 行政区id
    /// </summary>
    public int districtId;
}
