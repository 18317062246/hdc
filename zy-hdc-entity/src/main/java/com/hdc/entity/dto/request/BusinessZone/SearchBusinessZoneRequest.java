package com.hdc.entity.dto.request.BusinessZone;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

/**
 * 搜索片区
 * */
@Data
public class SearchBusinessZoneRequest {
    /// <summary>
    /// 片区名字匹配
    /// </summary>
    public String zoneNameMatch ;

    /// <summary>
    /// 行政区名字匹配
    /// </summary>
    public String districtNameMatch ;

    /// <summary>
    /// 城市iD
    /// </summary>
    public int cityId;

    /// <summary>
    /// 行政区id
    /// </summary>
    public int districtID ;
}
