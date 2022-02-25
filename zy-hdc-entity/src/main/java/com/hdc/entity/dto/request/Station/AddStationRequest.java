package com.hdc.entity.dto.request.Station;

import com.hdc.entity.po.BaseInfo.Station;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加地铁站
**/
@Data
public class AddStationRequest {
    /**
     * 地铁站信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Station model;
}