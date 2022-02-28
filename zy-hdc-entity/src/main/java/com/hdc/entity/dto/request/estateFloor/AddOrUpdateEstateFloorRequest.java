package com.hdc.entity.dto.request.estateFloor;

import com.hdc.entity.po.estate.EstateFloorPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*添加/修改/删除楼层
**/
@Data
public class AddOrUpdateEstateFloorRequest {
    /**
     * 栋座ID
     **/
    public Integer buildingID;
    /**
     * 街道信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<EstateFloorPo> model;
}