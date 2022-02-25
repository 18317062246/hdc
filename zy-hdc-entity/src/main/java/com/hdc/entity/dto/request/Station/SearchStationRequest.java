package com.hdc.entity.dto.request.Station;

import io.swagger.annotations.ApiModelProperty;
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