package com.hdc.entity.po.Criteria;

import lombok.Data;

@Data
public class BusinessZoneCriteria  extends BaseCriteria {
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

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}