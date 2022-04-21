package com.hdc.entity.po.criteria;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

/**
*清晰工具列表搜索
**/
@Data
public class CleanCriteria  extends BaseSearch {
    /**
     * 楼盘名匹配
     **/
    public String estateNameMatch;

    /**
     * 排序
     **/
    public String orderBySQL = "UpdateTime DESC";
}
