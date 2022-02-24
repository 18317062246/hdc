package com.hdc.entity.dto;

import lombok.Data;

/**
 * 搜索基础类
 * */
@Data
public  abstract class BaseSearch {

    /// <summary>
    /// Gets or sets the page index.
    /// </summary>
    public int pageIndex;

    /// <summary>
    /// Gets or sets the page size.
    /// </summary>
    public int pageSize;
}
