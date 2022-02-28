package com.hdc.entity.dto.request.third;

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
    public UUID houseKeyId;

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
    public UUID directionKeyId;
}
