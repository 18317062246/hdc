package com.hdc.entity.vo;

import lombok.Data;

@Data
public class BuildingFloorInfoView {
    public BuildingFloorInfoView(Integer _floorID, String _floor,String _propertyUsage){
        floor=_floor;
        propertyUsage=_propertyUsage;
        floorID=_floorID;
    }

    private Integer floorID;

    private String floor;

    private String propertyUsage;
}
