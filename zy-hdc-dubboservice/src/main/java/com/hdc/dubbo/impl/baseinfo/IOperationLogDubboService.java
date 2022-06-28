package com.hdc.dubbo.impl.baseinfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.hdc.entity.po.operationLog.OperationLogPo;

/**
 * 操作日志服务
 * */
public interface IOperationLogDubboService {
    /**
     * 查询
     */
    DataResult<PageInfo<OperationLogPo>> searchOperationLog(SearchOperationLogRequest request);
}
