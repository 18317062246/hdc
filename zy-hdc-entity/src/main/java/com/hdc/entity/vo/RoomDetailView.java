package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RoomDetailView {

    public RoomDetailView(String _roomCode,Integer _buildingID){
        roomCode=_roomCode;
        buildingID=_buildingID;
    }


    private String roomCode;

    private Integer buildingID;
}
