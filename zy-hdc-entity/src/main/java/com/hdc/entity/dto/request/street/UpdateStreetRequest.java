package com.hdc.entity.dto.request.street;

import com.hdc.entity.po.baseInfo.StreetPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*更新街道信息
**/
@Data
public class UpdateStreetRequest {
    /**
     * 街道信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public StreetPo model;
}
