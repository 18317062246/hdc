package com.hdc.entity.po.criteria;

import lombok.Data;

import java.util.Date;

@Data
public class OperationLogCriteria extends BaseCriteria {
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
    /**
     * 关键字
     */
    public String orderBySQL = orderBySQL();


    @Override
    public String orderBySQL() {
        return "OperationID DESC";
    }
}
