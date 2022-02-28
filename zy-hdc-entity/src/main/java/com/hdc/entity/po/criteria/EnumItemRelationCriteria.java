package com.hdc.entity.po.criteria;

import lombok.Data;
/**
 * 枚举项关联搜索
 * */
@Data
public class EnumItemRelationCriteria extends BaseCriteria {

    /**
     * 枚举项id
     * */
    public Integer enumItemId;

    @Override
    public String orderBySQL() {
        return "Sequence ASC";
    }
}
