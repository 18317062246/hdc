package com.hdc.entity.dto.request.line;

import com.hdc.entity.po.baseInfo.LinePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加地铁线
**/
@Data
public class AddLineRequest {
    /**
     * 地铁线信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public LinePo model;
}
