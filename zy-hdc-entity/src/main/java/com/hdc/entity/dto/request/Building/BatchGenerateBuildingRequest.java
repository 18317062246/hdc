package com.hdc.entity.dto.request.Building;

import com.hdc.entity.po.BaseInfo.GenerateBuilding;
import lombok.Data;

/**
*批量生成栋座请求信息
**/
@Data
public class BatchGenerateBuildingRequest {
    /**
     * 批量生成栋座信息
     **/
    public GenerateBuilding model;
}
