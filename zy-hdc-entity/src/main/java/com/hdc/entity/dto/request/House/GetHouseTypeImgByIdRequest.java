package com.hdc.entity.dto.request.House;

import lombok.Data;

/**
*根据房间id获取图片关联信息
**/
@Data
public class GetHouseTypeImgByIdRequest {
    /**
     * 房间ID
     **/
    public Long houseId;
}