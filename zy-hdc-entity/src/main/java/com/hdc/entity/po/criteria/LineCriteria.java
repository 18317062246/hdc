package com.hdc.entity.po.criteria;

import lombok.Data;

/**
*地铁线数据分页显示
**/
@Data
public class LineCriteria extends BaseCriteria {
    @Override
    public String orderBySQL() {
        return null;
    }
}
