package com.hdc.entity.dto.request.BuildingStreet;

import com.hdc.entity.po.BaseInfo.BuildingStreetPo;

import java.util.List;

/**
 * 添加/修改/删除栋座街道
 * */
public class AddOrUpdateBuildingStreetRequest {
    /**
     * 栋座ID
     * */
    public int buildingID;
    /**
     * 街道信息
     * */
    public List<BuildingStreetPo> model;
}
