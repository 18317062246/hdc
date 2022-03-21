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
     * 房间id集合
     **/
    @ApiModelProperty(value = "房间id集合", required = true)
    public List<Long> houseIds;

    /**
     * 源栋座id
     **/
    @ApiModelProperty(value = "源栋座id", required = true)
    public Long originBuildingId;

    /**
     * 目标栋座id
     **/
    @ApiModelProperty(value = "目标栋座id", required = true)
    public Long targetBuildingId;
}
