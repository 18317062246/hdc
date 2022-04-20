package com.hdc.entity.dto.request.community;

import lombok.Data;

@Data
public class QueryEstateFrameInfoListRequest {
    private Integer pageIndex;
    private Integer pageSize;
    private Integer districtID;
    private Integer zoneID;
    private Integer gscopeID;
    private Integer cityID;
    private String communityName;
    private Integer lockID;
    private Integer propertyUsageID;
}
