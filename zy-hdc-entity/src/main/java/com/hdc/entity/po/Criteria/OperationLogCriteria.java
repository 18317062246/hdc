package com.hdc.entity.po.Criteria;

import lombok.Data;

import java.util.Date;

@Data
public class OperationLogCriteria extends BaseCriteria {
    /// <summary>
    /// 城市id
    /// </summary>
    public int cityId;
    /// <summary>
    /// 操作模块id
    /// </summary>
    public int moduleType;

    /// <summary>
    /// 操作项id
    /// </summary>
    public int operationItem;

    /// <summary>
    /// 操作类型
    /// </summary>
    public int operationType;

    /// <summary>
    /// 开始时间
    /// </summary>
    public Date startTime;

    /// <summary>
    /// 结束时间
    /// </summary>
    public Date endTime;

    /// <summary>
    /// 关键字
    /// </summary>
    public String keyWordMatch;


    @Override
    public String orderBySQL() {
        return "OperationID DESC";
    }
}
