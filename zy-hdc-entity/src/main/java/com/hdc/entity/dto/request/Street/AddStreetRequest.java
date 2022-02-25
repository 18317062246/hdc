package com.hdc.entity.dto.request.Street;

import com.hdc.entity.po.BaseInfo.Street;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加街道
**/
@Data
public class AddStreetRequest {
    /**
     * 街道信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Street nodel;
}
