package com.hdc.entity.dto.request.House;

import lombok.Data;

import java.util.List;

/**
*房源归属人请求信息
**/
@Data
public class HousePropertyChiefRequest {
    /**
     * 房间id 集合
     **/
    public List<Long> houseIds;
}