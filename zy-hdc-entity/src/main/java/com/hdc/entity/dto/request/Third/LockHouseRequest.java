package com.hdc.entity.dto.request.Third;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

/**
*房间信息操作
**/
@Data
public class LockHouseRequest {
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
}