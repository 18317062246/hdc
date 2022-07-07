package com.hdc.apidubbo.dto.request;

import com.hdc.apidubbo.dto.response.HdcHouseResponse;
import lombok.Data;

import java.io.Serializable;

/**
* A+新增房源的时候新增楼盘字典房间
**/
@Data
public class HdcAddHouseRequest implements Serializable {
    /**
     * 栋座KeyId
     **/
    public String buildingKeyId;

    /**
     * 朝向KEYID
     **/
    public String directionKeyId;

    /**
     * 房间信息
     **/
    public HdcHouseResponse model;

    /**
     * A+ token
     **/
    public String aToken;
}