package com.hdc.entity.dto.request.Line;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*根据地铁线id列表批量删除地铁线
**/
@Data
public class BatchDeleteLineRequest {
    /**
     * 地铁线id列表
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Integer> lineIdList;
}