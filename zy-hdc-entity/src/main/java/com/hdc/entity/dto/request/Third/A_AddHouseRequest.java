package com.hdc.entity.dto.request.Third;

import com.hdc.entity.po.House.House;
import lombok.Data;

import java.util.UUID;

/**
* A+新增房源的时候新增楼盘字典房间
**/
@Data
public class A_AddHouseRequest {
    /**
     * 栋座KeyId
     **/
    public UUID buildingKeyId;

    /**
     * 朝向KEYID
     **/
    public UUID directionKeyId;

    /**
     * 房间信息
     **/
    public House model;
}