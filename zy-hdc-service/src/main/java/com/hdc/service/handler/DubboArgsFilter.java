package com.hdc.service.handler;


import cn.hutool.extra.spring.SpringUtil;
import com.alibaba.dubbo.common.Constants;
import com.alibaba.fastjson.JSON;
import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.po.baseInfo.ErrorLogPo;
import com.hdc.service.config.ServiceAppConfig;
import com.hdc.service.service.baseInfo.ErrorLogService;
import com.hdc.service.service.dubbo.JwtAService;
import com.hdc.service.utils.AuthUserUtils;
import com.hdc.utils.ConstantUtils;
import com.hdc.utils.SHA256Utils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;
import org.apache.dubbo.rpc.service.GenericService;

import java.util.Arrays;
import java.util.List;

/**
 * 获取用户登录token 给与dubbo服务
 * */
@Slf4j
@Activate(group = {Constants.CONSUMER, Constants.PROVIDER}, order = -30000)
public class DubboArgsFilter implements Filter {
    //无需验证URL
    private static List<String> returnUrl = Arrays.asList("login");

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        String serviceInterface = invoker.getUrl().getServiceInterface();
        String methodName = invocation.getMethodName();
        //A+
        String atoken = RpcContext.getContext().getAttachment(ConstantUtils.ADUBBO_TOKEN);
        //hdc
        String token = RpcContext.getContext().getAttachment(ConstantUtils.WEB_TOKEN);
        //第三方
        String thirdToken = RpcContext.getContext().getAttachment(ConstantUtils.HDC_TOKEN);
        String thirdTime_Stamp = RpcContext.getContext().getAttachment(ConstantUtils.HDC_TOKEN_TIME_STAMP);
        String thirdToken_Key = RpcContext.getContext().getAttachment(ConstantUtils.HDC_TOKEN_KEY);
        try {
            log.info("DubboArgsFikter atoken ： " + atoken);
            //无需验证URL
            for (String str : returnUrl) {
                if (methodName.contains(str)) {
                    return invokerHandler(invoker.invoke(invocation), invoker, invocation);
                }
            }
            JwtInitProperties jwtInitProperties = (JwtInitProperties) SpringUtil.getBean(JwtInitProperties.class);
            ServiceAppConfig serviceAppConfig = (ServiceAppConfig) SpringUtil.getBean(ServiceAppConfig.class);
            AuthUserUtils authUserUtils = (AuthUserUtils) SpringUtil.getBean(AuthUserUtils.class);
            //A+验证
            if (!StringUtils.isEmpty(atoken) && atoken.startsWith(jwtInitProperties.A_JWT_TOKEN_PREFIX)) {
                log.info("A+ token:" + atoken);
                if (authUserUtils.checkAplusUserInfo(atoken)) {
                    return invokerHandler(invoker.invoke(invocation), invoker, invocation);
                }
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
            if (serviceInterface.contains("IAPlusDubboService") || serviceInterface.contains("IADubboService")
                    || serviceInterface.contains("IThirdDubboService")) {
                //第三方认证
                if (!StringUtils.isEmpty(thirdToken) && !StringUtils.isEmpty(thirdTime_Stamp) && !StringUtils.isEmpty(thirdToken_Key)) {
                    Long startTime = Long.parseLong(thirdTime_Stamp);
                    Long endTime = System.currentTimeMillis();    //获取毫秒数
                    Long timeDifference = endTime - startTime;
                    Long second = timeDifference / 1000;  //计算秒
                    if (second > 60 * 3) {
                        //验证三分钟
                        throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
                    }
                    if (thirdToken_Key.equals(serviceAppConfig.THIRD_AUTH_PUBLIC_KEY)) {
                        String authStr = SHA256Utils.getSHA256(serviceAppConfig.THIRD_AUTH_PRIVATE_KEY + "_" + thirdTime_Stamp);
                        if (authStr.equals(thirdToken)) {
                            return invokerHandler(invoker.invoke(invocation), invoker, invocation);
                        } else {
                            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
                        }
                    }
                    throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
                }
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
            //本项目验证
            if (StringUtils.isEmpty(token)) {
                throw new RuntimeException(ResultCode.TokenIsNull.getCode().toString());
            }
            if (authUserUtils.checkUserInfo(token)) {
                return invokerHandler(invoker.invoke(invocation), invoker, invocation);
            }

        } catch (Exception ex) {
            throw ex;
        }
        throw new RuntimeException(ResultCode.TokenIsNull.getCode().toString());
    }

    private Result invokerHandler(Result result, Invoker<?> invoker, Invocation invocation) {
        try {
            String serviceInterface = invoker.getUrl().getServiceInterface();
            String methodName = invocation.getMethodName();
            if (result.hasException() && GenericService.class != invoker.getInterface()) {
                Throwable exception = result.getException();
                ErrorLogPo po = new ErrorLogPo();
                po.setException(exception.getMessage());
                StringBuilder builder = new StringBuilder();
                for (StackTraceElement info : exception.getStackTrace()) {
                    builder.append(info.toString() + "\r\n");
                }
                po.setStacktrace(builder.toString());
                try {
                    po.setRequest(JSON.toJSONString(invocation.getArguments()));
                } catch (Exception eee) {
                    po.setRequest("不可识别");
                }
                po.setOperationName(serviceInterface + "." + methodName);
                ErrorLogService errorLogService = (ErrorLogService) SpringUtil.getBean(ErrorLogService.class);
                errorLogService.addErrorLog(po);
            }
        } catch (Exception ex1) {
            log.info(ex1.getMessage());
        }
        return result;
    }
}