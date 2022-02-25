package com.hdc.entity.dto.request.UplinkInfo;

import com.hdc.entity.po.Building.BuildingUplinkInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加/修改 栋座表附加工商写字楼信息
**/
@Data
public class AddOrUpdateBuildingUplinkInfoRequest {
    /**
     * 栋座表附加工商写字楼信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public BuildingUplinkInfo model;
}