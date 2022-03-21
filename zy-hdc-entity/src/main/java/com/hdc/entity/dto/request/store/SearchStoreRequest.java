package com.hdc.entity.dto.request.store;

import com.hdc.entity.po.criteria.BaseCriteria;
import lombok.Data;

/**
*门店搜索
**/
@Data
public class SearchStoreRequest extends BaseCriteria {
    /**
     * 门店名字模糊匹配
     **/
    public String storeNameMatch;

    /**
     * 板块名字匹配
     **/
    public String gscopeNameMatch;

    /**
     * 行政区名字匹配
     **/
    public String districtNameMatch;

    @Override
    public String orderBySQL() {
        return null;
    }
}
