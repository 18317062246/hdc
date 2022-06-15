package com.hdc.service.dubbo;

import com.centaline.aplus.common.constant.DubboRegistry;
import com.centaline.aplus.securitycenter.DataResult;
import com.centaline.aplus.securitycenter.permission.dto.CheckPermissionResultDto;
import com.centaline.aplus.securitycenter.permission.query.VerifyPermissionQry;
import com.centaline.aplus.securitycenter.permission.service.PermissionService;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.service.config.ServiceAppConfig;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * A+ 权限服务
 * */
@Service
public class APermissionService {

    @Autowired
    private AuthUserUtils authUserUtils;
    @Autowired
    private ServiceAppConfig serviceAppConfig;


    @DubboReference(interfaceClass = PermissionService.class, registry = DubboRegistry.securitycenter)
    private PermissionService permissionService;

    public Boolean verifyPermissions(String code) {
        if(!serviceAppConfig.verifyPermission) {
            return true;
        }
        AuthorizedUserPo userPo = authUserUtils.getCurrentUserInfo();
        List<String> codes = new ArrayList<>();
        codes.add(code);
        VerifyPermissionQry var1 = new VerifyPermissionQry();
        var1.setUserKeyId(userPo.getUserKeyId());
        var1.setPermissionCodes(codes);
        DataResult<List<CheckPermissionResultDto>> result = permissionService.verifyPermissions(var1);
        if (result == null || result.getFlag() == false || CollectionUtils.isEmpty(result.getData())) {
            return false;
        }
        return result.getData().get(0).getIsAllowed();
    }
}