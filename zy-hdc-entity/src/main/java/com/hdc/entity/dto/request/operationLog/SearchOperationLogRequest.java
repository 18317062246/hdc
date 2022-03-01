package com.hdc.entity.dto.request.operationLog;

import com.hdc.entity.dto.BaseSearch;
import com.hdc.entity.po.criteria.OperationLogCriteria;
import lombok.Data;

import java.util.Date;

/**
 * 更新地理片区
 * */
@Data
public class SearchOperationLogRequest extends BaseSearch {
    /**
     * 城市id
     */
    public Integer cityId;
    /**
     * 操作模块id
     */
    public Integer moduleType;

    /**
     * 操作项id
     */
    public Integer operationItem;

    /**
     * 操作类型
     */
    public Integer operationType;
    /**
     * 开始时间
     */
    public Date startTime;
    /**
     * 结束时间
     */
    public Date endTime;
    /**
     * 关键字
     */
    public String keyWordMatch;
}
