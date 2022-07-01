package com.hdc.web.filter;


import com.hdc.utils.ConstantUtils;
import org.apache.commons.lang3.StringUtils;
import com.alibaba.dubbo.common.Constants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
/**
 * 获取用户登录token 给与dubbo服务
 * */
@Activate(group = {Constants.CONSUMER, Constants.PROVIDER}, order = -30000)
public class DubboArgsFikter implements Filter {
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Cookie[] cookies = request.getCookies();
        String token = null;
        String atoken = null;
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
                    token = cookie.getValue();
                }
                if (StringUtils.isEmpty(atoken)) {
                    if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
                        atoken = cookie.getValue();
                    }
                }
            }
        }
        if (!StringUtils.isEmpty(atoken)) {
            //A+ token
            RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN, atoken);
        }else
        {
            RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  request.getHeader(ConstantUtils.A_TOKEN));
        }
        if (!StringUtils.isEmpty(token)) {
            //hdc token
            RpcContext.getContext().setAttachment(ConstantUtils.WEB_TOKEN, token);
        }else
        {
            RpcContext.getContext().setAttachment(ConstantUtils.WEB_TOKEN,  request.getHeader(ConstantUtils.WEB_TOKEN));
        }
        //api TOKEN
        RpcContext.getContext().setAttachment(ConstantUtils.HDC_TOKEN, request.getHeader(ConstantUtils.HDC_TOKEN));
        RpcContext.getContext().setAttachment(ConstantUtils.HDC_TOKEN_TIME_STAMP, request.getHeader(ConstantUtils.HDC_TOKEN_TIME_STAMP));
        RpcContext.getContext().setAttachment(ConstantUtils.HDC_TOKEN_KEY, request.getHeader(ConstantUtils.HDC_TOKEN_KEY));
        return invoker.invoke(invocation);
    }
}