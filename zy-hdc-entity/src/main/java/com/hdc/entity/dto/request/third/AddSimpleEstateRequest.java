package com.hdc.entity.dto.request.third;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

/**
* A+/CCAI回写建筑面积，锁定房间
**/
public class AddSimpleEstateRequest implements Serializable {
    public Integer cityId;
    /**
     * 行政区id
     **/
    public Integer districtID;

    /**
     * 板块id
     **/
    public Integer gscopeID;

    /**
     * 地理片区id
     **/
    public Integer zoneID;

    /**
     * 楼盘名称
     **/
    public String estateName;
    public String userName;
    public String userNo;

    /**
     * 是否大楼盘
     **/
    public Boolean isBigEstate = false;

    @JsonProperty("IsBigEstate")
    public Boolean getBigEstate() {
        return isBigEstate;
    }

    public void setBigEstate(Boolean bigEstate) {
        isBigEstate = bigEstate;
    }

    @JsonProperty("CityId")
    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    @JsonProperty("DistrictID")
    public Integer getDistrictID() {
        return districtID;
    }

    public void setDistrictID(Integer districtID) {
        this.districtID = districtID;
    }

    @JsonProperty("GscopeID")
    public Integer getGscopeID() {
        return gscopeID;
    }

    public void setGscopeID(Integer gscopeID) {
        this.gscopeID = gscopeID;
    }

    @JsonProperty("ZoneID")
    public Integer getZoneID() {
        return zoneID;
    }

    public void setZoneID(Integer zoneID) {
        this.zoneID = zoneID;
    }

    @JsonProperty("EstateName")
    public String getEstateName() {
        return estateName;
    }

    public void setEstateName(String estateName) {
        this.estateName = estateName;
    }

    @JsonProperty("UserName")
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @JsonProperty("UserNo")
    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }
}