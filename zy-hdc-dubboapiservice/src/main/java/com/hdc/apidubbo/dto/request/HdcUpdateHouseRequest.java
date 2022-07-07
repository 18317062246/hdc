package com.hdc.apidubbo.dto.request;


import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
*A+回写房间的建筑面积，实用面积
**/
@Data
public class HdcUpdateHouseRequest implements Serializable {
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

    /**
     * A+ token
     **/
    public String aToken;
}
