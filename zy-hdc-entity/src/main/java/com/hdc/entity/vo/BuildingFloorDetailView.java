package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BuildingFloorDetailView {

    public BuildingFloorDetailView(String _roomNoRule){
        roomNoRule=_roomNoRule;

    }

    private Integer floorID;

    private String roomNoRule;

    private Integer buildingID;
}
