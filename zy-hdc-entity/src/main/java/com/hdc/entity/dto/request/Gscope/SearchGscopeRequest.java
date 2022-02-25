package com.hdc.entity.dto.request.Gscope;

import lombok.Data;

/**
*搜索板块
**/
@Data
public class SearchGscopeRequest {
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
}