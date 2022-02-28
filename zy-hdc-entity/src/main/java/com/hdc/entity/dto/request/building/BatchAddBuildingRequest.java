package com.hdc.entity.dto.request.building;


import com.hdc.entity.po.building.BuildingPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 栋座请求信息
 * */
@Data
public class BatchAddBuildingRequest {
    /**
     * 栋座信息
     */
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<BuildingPo> buildings;
}
