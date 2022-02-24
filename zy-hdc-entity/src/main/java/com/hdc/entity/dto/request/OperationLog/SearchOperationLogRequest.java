package com.hdc.entity.dto.request.OperationLog;

import com.hdc.entity.dto.BaseSearch;
import com.hdc.entity.po.Criteria.OperationLogCriteria;
import lombok.Data;

/**
 * 更新地理片区
 * */
@Data
public class SearchOperationLogRequest extends BaseSearch {
    /**
     *搜索条件
     */
    public OperationLogCriteria criteria;
}
