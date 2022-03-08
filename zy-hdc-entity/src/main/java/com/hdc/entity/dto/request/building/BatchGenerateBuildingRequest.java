package com.hdc.entity.dto.request.building;

import com.hdc.entity.po.building.GenerateBuildingPo;
import lombok.Data;

/**
*批量生成栋座请求信息
**/
@Data
public class BatchGenerateBuildingRequest {
    /**
     * 批量生成栋座信息
     **/
    public GenerateBuildingPo model;
}
