package com.hdc.entity.po.Criteria;

import lombok.Data;

/**
 * 搜索基础类
 * */
@Data
public  abstract class BaseCriteria {

    /**
    *Gets or sets the page index.
    **/
    public Integer pageIndex;

    /**
    *Gets or sets the page size.
    **/
    public Integer pageSize;

    public abstract String orderBySQL();
}
