package com.hdc.entity.dto.request.buildingStreet;

import com.hdc.entity.po.building.BuildingStreetPo;
import lombok.Data;

import java.util.List;

/**
 * 添加/修改/删除栋座街道
 * */
@Data
public class AddOrUpdateBuildingStreetRequest {
    /**
     * 街道信息
     * */
    public List<BuildingStreetPo> model;
}
