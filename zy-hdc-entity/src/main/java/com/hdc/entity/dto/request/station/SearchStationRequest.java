package com.hdc.entity.dto.request.station;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

/**
*地铁站搜索
**/
@Data
public class SearchStationRequest extends BaseSearch {

    /**
     *地铁线ID
     **/
    public Integer lineId;
}