package com.hdc.entity.dto.request.Clean;

import lombok.Data;

/**
*查找对比结果
**/
@Data
public class CleanDataDifferentRequest {
    /**
    *房源编码
    **/
    public String estateCode ;

    /**
    *差异类型 0全部 ,1多余,2缺少
    **/
    public Integer differentType ;

    /**
    *对比类型  0房号 1栋座
    **/
    public Integer contrastType ;
}

