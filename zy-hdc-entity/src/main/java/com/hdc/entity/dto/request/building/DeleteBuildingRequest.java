package com.hdc.entity.dto.request.building;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*删除栋座请求
**/
@Data
public class DeleteBuildingRequest {
    /**
     * ID集合
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> ids;
}
