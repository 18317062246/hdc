package com.hdc.entity.vo;

import lombok.Data;

@Data
public class HouseModelInfoView {
    public HouseModelInfoView(String _roomNumber,String _imageUrl){
        roomNumber=_roomNumber;
        imageUrl=_imageUrl;
    }

    private String imageUrl;

    private String roomNumber;
}
