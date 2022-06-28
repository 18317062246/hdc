package com.hdc.entity.dto.request.third;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.hdc.entity.po.third.HouseApiPo;

import java.io.Serializable;

/**
* A+新增房源的时候新增楼盘字典房间
**/
public class A_AddHouseRequest implements Serializable {
    /**
     * 栋座KeyId
     **/
    public String buildingKeyId;

    /**
     * 朝向KEYID
     **/
    public String directionKeyId;

    /**
     * 房间信息
     **/
    public HouseApiPo model;

    public String userNo;
    public String userName;

    @JsonProperty("BuildingKeyId")
    public String getBuildingKeyId() {
        return buildingKeyId;
    }

    public void setBuildingKeyId(String buildingKeyId) {
        this.buildingKeyId = buildingKeyId;
    }

    @JsonProperty("DirectionKeyId")
    public String getDirectionKeyId() {
        return directionKeyId;
    }

    public void setDirectionKeyId(String directionKeyId) {
        this.directionKeyId = directionKeyId;
    }

    @JsonProperty("Model")
    public HouseApiPo getModel() {
        return model;
    }

    public void setModel(HouseApiPo model) {
        this.model = model;
    }

    @JsonProperty("UserNo")
    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    @JsonProperty("UserName")
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}