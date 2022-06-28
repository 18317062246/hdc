package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IOperationLogDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.hdc.entity.po.operationLog.OperationLogPo;
import com.hdc.service.service.baseInfo.OperationLogService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IOperationLogDubboService.class)
public class OperationLogDubboService implements IOperationLogDubboService {
    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private APermissionService aPermissionService;

    /**
     * 查询
     */
    @Override
    public DataResult<PageInfo<OperationLogPo>> searchOperationLog(SearchOperationLogRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.log") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(operationLogService.searchByCriteria(request));
    }
}