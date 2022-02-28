package com.hdc.entity.dto.request.building;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*修改栋座竣工年份
**/
@Data
public class UpdateBuildingCompleteYearRequest {
    /**
     * 栋座id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> buildingIDs;

    /**
     * 竣工年份
     **/
    public Long completeYear;
}