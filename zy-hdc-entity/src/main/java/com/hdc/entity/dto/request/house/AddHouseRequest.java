package com.hdc.entity.dto.request.house;

import com.hdc.entity.po.house.HousePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加房间信息
**/
@Data
public class AddHouseRequest {
    /**
     * 房间信息
     **/
    @ApiModelProperty(value = "房间信息", required = true)
    public HousePo model;
}