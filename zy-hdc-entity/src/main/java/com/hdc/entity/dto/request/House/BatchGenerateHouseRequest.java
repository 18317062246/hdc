package com.hdc.entity.dto.request.House;

import com.hdc.entity.po.House.GenerateHouse;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*批量生成房间请求信息
**/
@Data
public class BatchGenerateHouseRequest {
    /**
     * 批量生成房间信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public GenerateHouse model;
}
