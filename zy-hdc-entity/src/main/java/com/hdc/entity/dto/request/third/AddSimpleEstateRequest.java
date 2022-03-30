package com.hdc.entity.dto.request.third;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
* A+/CCAI回写建筑面积，锁定房间
**/
@Data
public class AddSimpleEstateRequest {
    @JSONField(name = "CityId")
    public Integer cityId;
    /**
     * 行政区id
     **/
    @JSONField(name = "DistrictID")
    public Integer districtID;

    /**
     * 板块id
     **/
    @JSONField(name = "GscopeID")
    public Integer gscopeID;

    /**
     * 地理片区id
     **/
    @JSONField(name = "ZoneID")
    public Integer zoneID;

    /**
     * 楼盘名称
     **/
    @JSONField(name = "EstateName")
    public String estateName;
    @JSONField(name = "UserName")
    public String userName;
    @JSONField(name = "UserNo")
    public String userNo;
}
