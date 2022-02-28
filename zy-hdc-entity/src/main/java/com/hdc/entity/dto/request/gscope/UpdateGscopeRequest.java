package com.hdc.entity.dto.request.gscope;

import com.hdc.entity.po.baseInfo.GscopePo;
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
    public GscopePo model;
}