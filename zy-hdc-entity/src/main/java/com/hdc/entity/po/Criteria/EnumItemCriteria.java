package com.hdc.entity.po.Criteria;

import lombok.Data;

@Data
public class EnumItemCriteria extends BaseCriteria {

    /// <summary>
    /// 枚举id
    /// </summary>
    public int enumId;

    /// <summary>
    /// 枚举英文名
    /// </summary>
    public String enumName;

    /// <summary>
    /// 枚举名
    /// </summary>
    public String enumDescription;

    /// <summary>
    /// 枚举项id
    /// </summary>
    public int enumItemId;


    /// <summary>
    /// 是否官网显示
    /// </summary>
    public boolean isShow;


    @Override
    public String orderBySQL() {
        return "Sequence ASC,UpdateTime DESC";
    }
}