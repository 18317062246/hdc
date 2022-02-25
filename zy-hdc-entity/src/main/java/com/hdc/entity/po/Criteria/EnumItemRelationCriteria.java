package com.hdc.entity.po.Criteria;

import lombok.Data;
/**
 * 枚举项关联搜索
 * */
@Data
public class EnumItemRelationCriteria extends BaseCriteria {

    /**
     * 枚举项id
     * */
    public int EnumItemId;

    @Override
    public String orderBySQL() {
        return "Sequence ASC";
    }
}
