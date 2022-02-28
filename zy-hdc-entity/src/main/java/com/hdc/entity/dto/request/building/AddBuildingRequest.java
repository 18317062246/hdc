package com.hdc.entity.dto.request.building;

import com.hdc.entity.po.building.BuildingPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 栋座请求信息
 * */
@Data
public class AddBuildingRequest {
    /**
     * 栋座请求信息
     */
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public BuildingPo model;

}