package com.hdc.entity.dto.request.line;

import com.hdc.entity.dto.BaseSearch;
import com.hdc.entity.po.criteria.LineCriteria;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*地铁线搜索
**/
@Data
public class SearchLineRequest    extends BaseSearch {
    /**
     * 地铁线数据分页显示
     **/
    @ApiModelProperty(value = "地铁线数据分页", required = true)
    public LineCriteria model;
}