package com.hdc.service.dubbo;

import com.centaline.aplus.common.constant.DubboRegistry;
import com.centaline.aplus.securitycenter.DataResult;
import com.centaline.aplus.securitycenter.permission.dto.CheckPermissionResultDto;
import com.centaline.aplus.securitycenter.permission.query.VerifyPermissionQry;
import com.centaline.aplus.securitycenter.permission.service.PermissionService;
import com.centaline.aplus.securitycenter.system.dto.ParameterRpcDto;
import com.centaline.aplus.securitycenter.system.query.ParameterRpcQry;
import com.centaline.aplus.securitycenter.system.service.ParameterService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * A+ 权限服务
 * */
@Service
public class APermissionService {
    @DubboReference(interfaceClass = ParameterService.class, registry = DubboRegistry.securitycenter)
    private ParameterService parameterService;
    @DubboReference(interfaceClass = PermissionService.class, registry = DubboRegistry.securitycenter)
    private PermissionService permissionService;


    public DataResult<List<ParameterRpcDto>> queryParameterByCondition(ParameterRpcQry var1) {
        return parameterService.queryParameterByCondition(var1);
    }

    public DataResult<List<CheckPermissionResultDto>> verifyPermissions(VerifyPermissionQry var1) {
        return permissionService.verifyPermissions(var1);
    }
}