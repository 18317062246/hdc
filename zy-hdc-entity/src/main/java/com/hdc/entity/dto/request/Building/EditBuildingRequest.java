package com.hdc.entity.dto.request.Building;

import com.hdc.entity.po.Building.Building;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*编辑栋座请求信息
**/
@Data
public class EditBuildingRequest {
    /**
     * 楼盘信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Building model;

}