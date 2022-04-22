package com.hdc.entity.vo;

import lombok.Data;

@Data
public class RoomTypeView {
    public RoomTypeView(String _roomTypeName){
        roomTypeName=_roomTypeName;

    }



    private String roomTypeName;
}
