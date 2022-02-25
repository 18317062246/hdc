package com.hdc.entity.po.Criteria;

import lombok.Data;

/**
*清洗工具对比结果查询条件
**/
@Data
public class CleanDataDifferentResultCriteria {
    /**
     * 房源编码
     **/
    public String estateCode;

    /**
     * 差异类型 0全部 ,1多余,2缺少
     **/
    public Integer differentType;

    /**
     * 对比类型  0房号 1栋座
     **/
    public Integer contrastType;
}