package com.hdc.entity.dto.request.third;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

/**
*A+回写房间的建筑面积，实用面积
**/
@Data
public class A_UpdateHouseRequest {
    /**
     * 对应A+房间keyid
     **/
    @JSONField(name = "HouseKeyId")
    public String houseKeyId;

    /**
     * 建筑面积
     **/
    @JSONField(name = "BuildingArea")
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    @JSONField(name = "ActualArea")
    public BigDecimal actualArea;


    /**
     * 室
     **/
    @JSONField(name = "RoomNumber")
    public Integer roomNumber;

    /**
     * 厅
     **/
    @JSONField(name = "HallNumber")
    public Integer hallNumber;

    /**
     * 卫
     **/
    @JSONField(name = "ToiletNumber")
    public Integer toiletNumber;

    /**
     * 阳台
     **/
    @JSONField(name = "BalconyNumber")
    public Integer balconyNumber;

    /**
     * 朝向KEYID
     **/
    @JSONField(name = "DirectionKeyId")
    public String directionKeyId;

    @JSONField(name = "UserNo")
    public String userNo;
    @JSONField(name = "UserName")
    public String userName;

}
