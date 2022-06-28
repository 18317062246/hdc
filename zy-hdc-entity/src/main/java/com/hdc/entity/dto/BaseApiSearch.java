package com.hdc.entity.dto;


import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 搜索基础类
 * */
public  abstract class BaseApiSearch {

    /**
     * Gets or sets the page index.
     **/
    public Integer pageIndex;

    /**
     * Gets or sets the page size.
     **/
    public Integer pageSize;

    @JsonProperty("PageIndex")
    public Integer getPageIndex() {
        return pageIndex;
    }

    public void setPageIndex(Integer pageIndex) {
        this.pageIndex = pageIndex;
    }

    @JsonProperty("PageSize")
    public Integer getPageSize() {
        if (pageSize > 100) {
            pageSize = 100;
        }
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
