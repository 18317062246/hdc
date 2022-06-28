package com.hdc.entity.dto.request.third;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.math.BigDecimal;
/**
*A+/CCAI回写建筑面积，锁定房间
**/
public class A_LockHouseRequest implements Serializable {
    /**
     * 对应A+房间keyid
     **/
    public String houseKeyId;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;
    public String userNo;
    public String userName;

    @JsonProperty("HouseKeyId")
    public String getHouseKeyId() {
        return houseKeyId;
    }

    public void setHouseKeyId(String houseKeyId) {
        this.houseKeyId = houseKeyId;
    }

    @JsonProperty("BuildingArea")
    public BigDecimal getBuildingArea() {
        return buildingArea;
    }

    public void setBuildingArea(BigDecimal buildingArea) {
        this.buildingArea = buildingArea;
    }

    @JsonProperty("ActualArea")
    public BigDecimal getActualArea() {
        return actualArea;
    }

    public void setActualArea(BigDecimal actualArea) {
        this.actualArea = actualArea;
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
