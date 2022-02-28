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
     * 楼盘信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public HousePo model;
}