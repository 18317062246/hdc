package com.hdc.entity.vo;

import lombok.Data;

@Data
public class RoomInfoView {
    public RoomInfoView(String _roomCode){
        roomCode=_roomCode;
    }
    private String roomCode;
}
