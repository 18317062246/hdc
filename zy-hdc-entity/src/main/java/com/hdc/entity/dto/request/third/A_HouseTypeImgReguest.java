package com.hdc.entity.dto.request.third;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;


/**
*根据楼盘keyid或房间keyid 获取户型图
**/
public class A_HouseTypeImgReguest implements Serializable {
    /**
     * 楼盘keyid
     **/
    public String estateKeyId;

    /**
     * 房间keyid
     **/
    public String houseKeyId;
    public String userNo;
    public String userName;

    @JsonProperty("EstateKeyId")
    public String getEstateKeyId() {
        return estateKeyId;
    }

    public void setEstateKeyId(String estateKeyId) {
        this.estateKeyId = estateKeyId;
    }

    @JsonProperty("HouseKeyId")
    public String getHouseKeyId() {
        return houseKeyId;
    }

    public void setHouseKeyId(String houseKeyId) {
        this.houseKeyId = houseKeyId;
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