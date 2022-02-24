package com.hdc.entity.po.Criteria;

import lombok.Data;

/**
 * 搜索基础类
 * */
@Data
public  abstract class BaseCriteria {

    /// <summary>
    /// Gets or sets the page index.
    /// </summary>
    public int pageIndex;

    /// <summary>
    /// Gets or sets the page size.
    /// </summary>
    public int pageSize;

    public abstract String orderBySQL();
}
