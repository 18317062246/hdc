package com.hdc.entity.dto.request.EnumItem;

import lombok.Data;

/**
 * 枚举项关联搜索
 * */
@Data
public class SearchEnumItemRelationByCriteriaRequest {
    /**
     * 枚举项id
     * */
    public Integer enumItemId;
}
