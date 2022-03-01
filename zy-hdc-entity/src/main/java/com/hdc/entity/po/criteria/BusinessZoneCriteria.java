package com.hdc.entity.po.criteria;

import lombok.Data;

/**
 * DB 搜索实体
 * */
@Data
public class BusinessZoneCriteria  extends BaseCriteria {
    /**
     * 片区名字匹配
     */
    public String zoneNameMatch;

    /**
     * 行政区名字匹配
     */
    public String districtNameMatch;

    /**
     * 城市iD
     */
    public Integer cityId;

    /**
     * 行政区id
     */
    public Integer businessDistrictID;
    /**
     * 行政区id
     */
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}