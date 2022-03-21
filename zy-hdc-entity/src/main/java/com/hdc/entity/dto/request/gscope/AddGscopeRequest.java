package com.hdc.entity.dto.request.gscope;

import com.hdc.entity.po.baseInfo.GscopePo;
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
    @ApiModelProperty(value = "板块信息", required = true)
    public GscopePo model;
}