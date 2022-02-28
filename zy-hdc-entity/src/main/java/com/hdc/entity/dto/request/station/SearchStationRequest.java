package com.hdc.entity.dto.request.station;

import lombok.Data;

/**
*地铁站搜索
**/
@Data
public class SearchStationRequest {

    /**
     *地铁线ID
     **/
    public Integer lineId;
}