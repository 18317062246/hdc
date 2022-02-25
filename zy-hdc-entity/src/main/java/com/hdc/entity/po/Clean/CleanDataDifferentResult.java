package com.hdc.entity.po.Clean;

import lombok.Data;

/**
*清洗工具对比结果
**/
@Data
public class CleanDataDifferentResult {
    /**
     * 栋座名
     **/
    public String buildingName;

    /**
     * 房号
     **/
    public String roomNo;

    /**
     * 对比结果
     **/
    public String compareResult;
}