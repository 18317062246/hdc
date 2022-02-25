package com.hdc.entity.dto.request.House;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*删除房间请求
**/
@Data
public class DeleteHouseRequest {
    /**
     * ID集合
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> ids;
}
