package com.hdc.entity.dto.request.Store;

import lombok.Data;

/**
*门店搜索
**/
@Data
public class SearchStoreRequest {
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
}
