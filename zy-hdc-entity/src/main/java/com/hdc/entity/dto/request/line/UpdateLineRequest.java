package com.hdc.entity.dto.request.line;

import com.hdc.entity.po.baseInfo.LinePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据Id更新地铁线信息
**/
@Data
public class UpdateLineRequest {

    /**
     * 地铁线信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public LinePo model;
}
