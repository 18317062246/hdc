package com.hdc.entity.dto.request.house;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*批量转移房间 请求
**/
@Data
public class BatchTransferHouseRequest {
    /**
     * 房源id集合
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> HouseIds;

    /**
     * 源栋座id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Long OriginBuildingId;

    /**
     * 目标栋座id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Long TargetBuildingId;
}
