package com.hdc.entity.dto.request.estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*删除楼盘
**/
@Data
public class DeleteEstateRequest {
    /**
     * ID集合
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Integer> ids;
}
