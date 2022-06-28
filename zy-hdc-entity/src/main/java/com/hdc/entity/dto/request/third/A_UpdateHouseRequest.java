package com.hdc.entity.dto.request.third;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.math.BigDecimal;

/**
*A+回写房间的建筑面积，实用面积
**/
public class A_UpdateHouseRequest implements Serializable {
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


    /**
     * 室
     **/
    public Integer roomNumber;

    /**
     * 厅
     **/
    public Integer hallNumber;

    /**
     * 卫
     **/
    public Integer toiletNumber;

    /**
     * 阳台
     **/
    public Integer balconyNumber;

    /**
     * 朝向KEYID
     **/
    public String directionKeyId;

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

    @JsonProperty("RoomNumber")
    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    @JsonProperty("HallNumber")
    public Integer getHallNumber() {
        return hallNumber;
    }

    public void setHallNumber(Integer hallNumber) {
        this.hallNumber = hallNumber;
    }

    @JsonProperty("ToiletNumber")
    public Integer getToiletNumber() {
        return toiletNumber;
    }

    public void setToiletNumber(Integer toiletNumber) {
        this.toiletNumber = toiletNumber;
    }

    @JsonProperty("BalconyNumber")
    public Integer getBalconyNumber() {
        return balconyNumber;
    }

    public void setBalconyNumber(Integer balconyNumber) {
        this.balconyNumber = balconyNumber;
    }

    @JsonProperty("DirectionKeyId")
    public String getDirectionKeyId() {
        return directionKeyId;
    }

    public void setDirectionKeyId(String directionKeyId) {
        this.directionKeyId = directionKeyId;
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
