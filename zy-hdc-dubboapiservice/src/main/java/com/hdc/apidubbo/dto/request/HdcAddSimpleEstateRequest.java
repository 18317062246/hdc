package com.hdc.apidubbo.dto.request;


import lombok.Data;

import java.io.Serializable;

/**
* A+/CCAI回写建筑面积，锁定房间
**/
@Data
public class HdcAddSimpleEstateRequest implements Serializable {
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

    /**
     * A+ token
     **/
    public String aToken;

    /**
     * 是否大楼盘
     **/
    public Boolean isBigEstate = false;

}