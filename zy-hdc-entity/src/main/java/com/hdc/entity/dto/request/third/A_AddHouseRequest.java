package com.hdc.entity.dto.request.third;

import com.alibaba.fastjson.annotation.JSONField;
import com.hdc.entity.po.house.HousePo;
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
    @JSONField(name = "BuildingKeyId")
    public String buildingKeyId;

    /**
     * 朝向KEYID
     **/
    @JSONField(name = "DirectionKeyId")
    public String directionKeyId;

    /**
     * 房间信息
     **/
    @JSONField(name = "Model")
    public HousePo model;

    @JSONField(name = "UserNo")
    public String userNo;
    @JSONField(name = "UserName")
    public String userName;
}