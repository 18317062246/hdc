package com.hdc.entity.dto.request.Estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*楼盘二级市场转三级市场
**/
@Data
public class SetMarketLevelToThreeByEstateIdRequest {
    /**
     * 楼盘id列表
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Integer> estateIds;
}