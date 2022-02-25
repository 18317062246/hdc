package com.hdc.entity.dto.request.Gscope;

import com.hdc.entity.po.BaseInfo.Gscope;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加板块
**/
@Data
public class AddGscopeRequest {
    /**
     * 板块信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Gscope model;
}