package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class RoomGroupByFloorView {


    private Long buildingID;

    private List<RoomInfoView> rooms;

    private String floor;


}
