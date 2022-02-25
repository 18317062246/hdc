package com.hdc.entity.dto.request.Gscope;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*检查板块名字是否重复
**/
@Data
public class CheckGscopeNameRequest {

    /**
     * 板块名字
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public String gscopeName;

    /**
     * 板块id
     **/
    public Integer gscopeId;

    /**
     * 行政区ID
     **/
    public Integer districtId;
}