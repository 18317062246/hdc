package com.hdc.entity.dto.request.buildingFloor;

import com.hdc.entity.po.building.BuildingFloorPo;
import lombok.Data;

import java.util.List;

/**
 * 修改楼层动作信息
 * */
@Data
public class UpdateBuildingFloorRequest {
    /**
     * 楼层信息 floorID 大于O  为修改
     * */
    public BuildingFloorPo model;
}
