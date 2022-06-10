package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BuildingFloorInfoView {
    public BuildingFloorInfoView(Integer _floorID, String _floor,String _propertyUsage){
        floor=_floor;
        propertyUsage=_propertyUsage;
        floorID=_floorID;
    }

    private Integer floorID;

    private String floor;

    private String propertyUsage;

    /**
     * 楼层描述
     **/
    public String floorDESC;

    public String floorName;

    /**
     * 只租不售
     **/
    public String isOnlyRent;
    /**
     * 禁止放盘
     **/
    public String noPublic;

    /**
     * 房号规则
     **/
    public Integer roomNoRule;
}
