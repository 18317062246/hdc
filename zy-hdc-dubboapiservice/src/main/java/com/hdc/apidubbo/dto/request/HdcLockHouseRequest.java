package com.hdc.apidubbo.dto.request;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
/**
*A+/CCAI回写建筑面积，锁定房间
**/
@Data
public class HdcLockHouseRequest implements Serializable {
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
     * A+ token
     **/
    public String aToken;
}
