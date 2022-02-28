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
     * 楼盘信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public HousePo model;

}

