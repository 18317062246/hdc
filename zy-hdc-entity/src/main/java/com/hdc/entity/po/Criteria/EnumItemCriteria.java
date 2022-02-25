package com.hdc.entity.po.Criteria;

import lombok.Data;

@Data
public class EnumItemCriteria extends BaseCriteria {
    /**
     * 枚举id
     */
    public Integer enumId;

    /**
     * 枚举英文名
     */
    public String enumName;

    /**
     * 枚举名
     */
    public String enumDescription;
    /**
     * 枚举项id
     */
    public Integer enumItemId;
    /**
     * 是否官网显示
     */
    public Boolean isShow;


    @Override
    public String orderBySQL() {
        return "Sequence ASC,UpdateTime DESC";
    }
}