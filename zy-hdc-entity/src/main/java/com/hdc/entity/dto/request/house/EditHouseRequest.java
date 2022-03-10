package com.hdc.entity.dto.request.house;

import com.hdc.entity.po.house.HousePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*编辑房间
**/
@Data
public class EditHouseRequest {
    /**
     * 房间信息
     **/
    @ApiModelProperty(value = "房间信息", required = true)
    public HousePo model;

}

