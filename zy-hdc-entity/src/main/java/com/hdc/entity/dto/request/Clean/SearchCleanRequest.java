package com.hdc.entity.dto.request.Clean;

import lombok.Data;

/**
*搜索清洗工具列表
**/
@Data
public class SearchCleanRequest {
    /**
     * 楼盘名匹配
     **/
    public String estateNameMatch;
}
