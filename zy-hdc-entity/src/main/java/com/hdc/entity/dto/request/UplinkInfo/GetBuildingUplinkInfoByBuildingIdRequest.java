package com.hdc.entity.dto.request.UplinkInfo;

import lombok.Data;

/**
*根据BuildingId获取栋座表附加工商写字楼信息
**/
@Data
public class GetBuildingUplinkInfoByBuildingIdRequest {
    /**
     * BuildingId
     **/
    public Long buildingId;
}
