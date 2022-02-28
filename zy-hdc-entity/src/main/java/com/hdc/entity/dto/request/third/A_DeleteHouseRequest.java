package com.hdc.entity.dto.request.third;

import lombok.Data;

import java.util.List;
import java.util.UUID;

/**
*A+根据房源keyid删除房间
**/
@Data
public class A_DeleteHouseRequest {
    /**
     * 对应A+房间keyids
     **/
    public List<UUID> houseKeyIds;
}
