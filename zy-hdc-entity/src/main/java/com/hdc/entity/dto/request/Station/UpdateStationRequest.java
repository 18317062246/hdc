package com.hdc.entity.dto.request.Station;

import com.hdc.entity.po.BaseInfo.Station;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据地铁站id更新地铁站信息
**/
@Data
public class UpdateStationRequest {
    /**
     * 地铁站信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Station model;
}
