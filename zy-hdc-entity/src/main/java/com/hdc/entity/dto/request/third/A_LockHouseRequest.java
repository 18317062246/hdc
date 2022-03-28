package com.hdc.entity.dto.request.third;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

/**
*A+/CCAI回写建筑面积，锁定房间
**/
@Data
public class A_LockHouseRequest {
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
    @JSONField(name = "UserNo")
    public String userNo;
    @JSONField(name = "UserName")
    public String userName;
}
