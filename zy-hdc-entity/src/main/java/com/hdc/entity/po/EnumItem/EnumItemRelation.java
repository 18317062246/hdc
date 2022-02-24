package com.hdc.entity.po.EnumItem;

import lombok.Data;

/**
 * 枚举项关联枚举项
 * */
@Data
public class EnumItemRelation {
    /// <summary>
    /// 枚举项id
    /// </summary>
    public int itemID;

    /// <summary>
    /// 关联的枚举项id
    /// </summary>
    public int relationItemID;
}
