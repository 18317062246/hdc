package com.hdc.entity.po.criteria;

import lombok.Data;

/**
*板块搜索
**/
@Data
public class GscopeCriteria extends BaseCriteria {
    /**
     * 板块名字匹配
     **/
    public String gscopeNameMatch;

    /**
     * 行政区名字匹配
     **/
    public String districtNameMatch;

    /**
     * 行政区Id
     **/
    public Integer districtID;

    @Override
    public String orderBySQL() {
        return null;
    }
}