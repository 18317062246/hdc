package com.hdc.entity.po.criteria;

import lombok.Data;

/**
*枚举搜索
**/
@Data
public class EnumCriteria {

    /**
     * 是否在官网显示
     **/
    public Boolean isShow;
    public String orderBySQL = "EnumID ASC";
}