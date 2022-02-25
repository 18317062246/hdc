package com.hdc.entity.dto.request.House;

import com.hdc.entity.po.House.House_HouseTypeImg;
import lombok.Data;

import java.util.List;

/**
*设置户型图关联
**/
@Data
public class SetHouseTypeImgLinkRequest {
    /**
     * 设置户型图集合
     **/
    public List<House_HouseTypeImg> houseTypeImgs;
}