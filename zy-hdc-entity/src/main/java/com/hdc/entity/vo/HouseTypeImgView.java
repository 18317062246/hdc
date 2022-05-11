package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class HouseTypeImgView {
    public HouseTypeImgView(String _roomNumber, String _imageUrl){
        roomNumber=_roomNumber;
        imageUrl=_imageUrl;
    }

    private String imageUrl;

    private String roomNumber;

    /**
     * 户型图id
     **/
    public Integer houseTypeImgID;
    /**
     * 户型图名称
     **/
    public String houseTypeName;
}
