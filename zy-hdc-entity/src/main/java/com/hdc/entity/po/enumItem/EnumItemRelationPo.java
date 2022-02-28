package com.hdc.entity.po.enumItem;

import lombok.Data;

/**
 * 枚举项关联枚举项
 * */
@Data
public class EnumItemRelationPo {
    /**
     * 枚举项id
     * */
    public Integer itemID;

    /**
     * 关联的枚举项id
     * */
    public Integer relationItemID;
}
