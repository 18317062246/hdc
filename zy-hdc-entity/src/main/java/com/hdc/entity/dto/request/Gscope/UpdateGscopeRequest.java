package com.hdc.entity.dto.request.Gscope;

import com.hdc.entity.po.BaseInfo.Gscope;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据城市id更新板块信息
**/
@Data
public class UpdateGscopeRequest {
    /**
     * 板块信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Gscope model;
}