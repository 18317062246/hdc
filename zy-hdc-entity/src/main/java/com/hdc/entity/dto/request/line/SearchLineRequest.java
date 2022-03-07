package com.hdc.entity.dto.request.line;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

/**
*地铁线搜索
**/
@Data
public class SearchLineRequest    extends BaseSearch {
    /**
     * 城市id
     **/
    public Integer cityId;

    /**
     * 排序
     **/
    public String orderBySQL = " Sequence ASC ,UpdateTime DESC ";
}