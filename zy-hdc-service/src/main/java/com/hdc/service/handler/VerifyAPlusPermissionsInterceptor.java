package com.hdc.service.handler;


import cn.hutool.extra.spring.SpringUtil;
import com.hdc.entity.dto.ResultCode;
import com.hdc.service.service.dubbo.APermissionService;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class VerifyAPlusPermissionsInterceptor implements MethodInterceptor {

    private static volatile APermissionService aPermissionService;
    private static Object object = new Object();

    @Nullable
    @Override
    public Object invoke(@Nonnull MethodInvocation invocation) throws Throwable {
        VerifyAPlusPermissions declaredMethod = invocation.getMethod().getAnnotation(VerifyAPlusPermissions.class);
        if (declaredMethod != null) {
            if (aPermissionService == null) {
                synchronized (object) {
                    if (aPermissionService == null) {
                        aPermissionService = (APermissionService) SpringUtil.getBean(APermissionService.class);
                    }
                }
            }
            if (aPermissionService.verifyPermissions(declaredMethod.code()) == false) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
        }
        return null;
    }
}
