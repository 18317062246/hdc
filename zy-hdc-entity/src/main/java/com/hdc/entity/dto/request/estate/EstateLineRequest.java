package com.hdc.entity.dto.request.estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据线路id和站点id获取楼盘id
**/
@Data
public class EstateLineRequest {
    /**
     * 线路id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer lineID;

    /**
     * 地铁站id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer stationID;
}