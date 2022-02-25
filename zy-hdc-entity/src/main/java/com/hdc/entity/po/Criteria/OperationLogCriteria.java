package com.hdc.entity.po.Criteria;

import lombok.Data;

import java.util.Date;

@Data
public class OperationLogCriteria extends BaseCriteria {
    /**
     * 城市id
     * */
    public int cityId;
    /**
     * 操作模块id
     * */
    public int moduleType;

    /**
     * 操作项id
     * */
    public int operationItem;

    /**
     * 操作类型
     * */
    public int operationType;
    /**
     * 开始时间
     * */
    public Date startTime;
    /**
     * 结束时间
     * */
    public Date endTime;
    /**
     * 关键字
     * */
    public String keyWordMatch;


    @Override
    public String orderBySQL() {
        return "OperationID DESC";
    }
}
