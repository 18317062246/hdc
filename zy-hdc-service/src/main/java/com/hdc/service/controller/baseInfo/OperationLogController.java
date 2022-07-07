package com.hdc.service.controller.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.hdc.entity.po.operationLog.OperationLogPo;
import com.hdc.service.service.baseInfo.OperationLogService;
import com.hdc.service.service.dubbo.APermissionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 操作日志服务
 * */
@Slf4j
@Controller
@RequestMapping("operationLog")
@Api(tags="操作日志")
public class OperationLogController {
    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private APermissionService aPermissionService;
    /**
     * 查询
     */
    @ApiOperation(value = "查询")
    @PostMapping("searchByCriteria")
    @ResponseBody
    public DataResult<PageInfo<OperationLogPo>> searchOperationLog(@RequestBody SearchOperationLogRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.log") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(operationLogService.searchByCriteria(request));
    }
}