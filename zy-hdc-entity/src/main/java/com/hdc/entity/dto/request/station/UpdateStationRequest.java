package com.hdc.entity.dto.request.station;

import com.hdc.entity.po.baseInfo.StationPo;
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
    public StationPo model;
}
