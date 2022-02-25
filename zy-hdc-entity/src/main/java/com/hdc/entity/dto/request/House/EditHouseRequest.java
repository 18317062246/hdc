package com.hdc.entity.dto.request.House;

import com.hdc.entity.po.House.House;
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
    public House model;

}

