package com.hdc.entity.dto.request.line;

import lombok.Data;

import java.io.Serializable;

/**
*地铁线搜索
**/
@Data
public class SearchLineRequest implements Serializable {
    /**
     * 城市id
     **/
    public Integer cityId;

    /**
     * 排序
     **/
    public String orderBySQL = " Sequence ASC ,UpdateTime DESC ";
}