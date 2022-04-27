package com.hdc.entity.dto.request.buildingFloor;

import com.hdc.entity.po.building.GenerateBuildingFloorPo;
import lombok.Data;

/**
*批量生成栋座请求信息
**/
@Data
public class BatchGenerateBuildingFloorRequest {
    /**
     * 批量生成栋座信息
     **/
    public GenerateBuildingFloorPo model;
}
