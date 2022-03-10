package com.hdc.entity.dto.request.station;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*检查地铁站名字是否存在
**/
@Data
public class CheckStationNameRequest {
    /**
     * 地铁站名
     **/
    @ApiModelProperty(value = "地铁站名", required = true)
    public String stationName;

    /**
     * 地铁站id
     **/
    public Integer stationId;

    /**
     * 地铁线id
     **/
    public Integer lineId;
}