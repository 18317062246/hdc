package com.hdc.entity.po.criteria;

import lombok.Data;

/**
 * 行政区搜索
 * */
@Data
public class DistrictCriteria {
    /**
     * 行政区名字匹配
     */
    public String districtNameMatch;
}