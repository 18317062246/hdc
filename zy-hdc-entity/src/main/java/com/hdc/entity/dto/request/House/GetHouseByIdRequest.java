package com.hdc.entity.dto.request.House;

import lombok.Data;

/**
*根据房间id 获取房间信息
**/
@Data
public class GetHouseByIdRequest {
    /**
     * 栋座ID
     **/
    public Long houseId;
}