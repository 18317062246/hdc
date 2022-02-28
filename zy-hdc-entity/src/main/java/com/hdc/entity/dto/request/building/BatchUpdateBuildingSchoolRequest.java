package com.hdc.entity.dto.request.building;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*批量更新栋座学校
**/
@Data
public class BatchUpdateBuildingSchoolRequest {
    /**
     * 学校列表
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Integer> schoolIds;
    /**
     * 栋座列表
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> buildingIds;
}
