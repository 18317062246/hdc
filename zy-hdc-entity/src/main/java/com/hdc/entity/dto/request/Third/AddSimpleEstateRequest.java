package com.hdc.entity.dto.request.Third;

import lombok.Data;

/**
* A+/CCAI回写建筑面积，锁定房间
**/
@Data
public class AddSimpleEstateRequest {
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
}
