package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RoomTypeView {
    public RoomTypeView(String _roomTypeName){
        roomTypeName=_roomTypeName;

    }

    private Integer roomTypeID;

    private String roomTypeName;
}
