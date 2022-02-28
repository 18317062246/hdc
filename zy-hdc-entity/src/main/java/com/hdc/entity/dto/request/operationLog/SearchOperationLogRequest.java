package com.hdc.entity.dto.request.operationLog;

import com.hdc.entity.dto.BaseSearch;
import com.hdc.entity.po.criteria.OperationLogCriteria;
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
