package com.hdc.entity.dto.request.third;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;
/**
*A+根据房源keyid删除房间
**/
public class A_DeleteHouseRequest implements Serializable {
    /**
     * 对应A+房间keyids
     **/
    public List<String> houseKeyIds;
    public String userNo;
    public String userName;

    @JsonProperty("HouseKeyIds")
    public List<String> getHouseKeyIds() {
        return houseKeyIds;
    }

    public void setHouseKeyIds(List<String> houseKeyIds) {
        this.houseKeyIds = houseKeyIds;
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
