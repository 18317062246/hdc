package com.hdc.entity.dto;

import lombok.Data;

/**
 * 搜索基础类
 * */
@Data
public  abstract class BaseSearch {

    /**
    *Gets or sets the page index.
    **/
    public Integer pageIndex;

    /**
    *Gets or sets the page size.
    **/
    public Integer pageSize;
}
