package com.hdc.entity.po.EnumItem;

import lombok.Data;

/**
 * 枚举项关联枚举项
 * */
@Data
public class EnumItemRelation {
    /**
     * 枚举项id
     * */
    public Integer itemID;

    /**
     * 关联的枚举项id
     * */
    public Integer relationItemID;
}
