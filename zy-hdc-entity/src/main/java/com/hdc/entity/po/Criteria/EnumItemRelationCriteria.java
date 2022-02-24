package com.hdc.entity.po.Criteria;

import lombok.Data;
/**
 * 枚举项关联搜索
 * */
@Data
public class EnumItemRelationCriteria extends BaseCriteria {

    /// <summary>
    /// 枚举项id
    /// </summary>
    public int EnumItemId;

    @Override
    public String orderBySQL() {
        return "Sequence ASC";
    }
}
