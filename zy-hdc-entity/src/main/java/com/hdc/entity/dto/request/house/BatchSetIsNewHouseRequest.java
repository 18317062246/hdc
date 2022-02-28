package com.hdc.entity.dto.request.house;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*批量设置一手房
**/
@Data
public class BatchSetIsNewHouseRequest {
    /**
     * 房间ID集合
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> houseIds;
}