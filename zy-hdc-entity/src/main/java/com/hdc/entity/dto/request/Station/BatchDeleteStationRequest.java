package com.hdc.entity.dto.request.Station;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*根据地铁站ID列表批量删除地铁站
**/
@Data
public class BatchDeleteStationRequest {
    /**
     * 地铁站ID列表
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Integer> stationIdList;
}
