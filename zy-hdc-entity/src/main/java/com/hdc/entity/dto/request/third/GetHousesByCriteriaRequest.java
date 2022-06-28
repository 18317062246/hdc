package com.hdc.entity.dto.request.third;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.hdc.entity.dto.BaseApiSearch;

import java.io.Serializable;

/**
*根据条件搜索房源
**/
public class GetHousesByCriteriaRequest extends BaseApiSearch implements Serializable {
    /**
     * 房源code
     **/
    public String houseCode;
    /**
     * 楼盘名
     **/
    public String estateName;
    /**
     * 栋座名
     **/
    public String buildingName;
    /**
     * 房间号
     **/
    public String roomNo;

    @JsonProperty("HouseCode")
    public String getHouseCode() {
        return houseCode;
    }

    public void setHouseCode(String houseCode) {
        this.houseCode = houseCode;
    }

    @JsonProperty("EstateName")
    public String getEstateName() {
        return estateName;
    }

    public void setEstateName(String estateName) {
        this.estateName=estateName;
    }

    @JsonProperty("BuildingName")
    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    @JsonProperty("RoomNo")
    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }
}