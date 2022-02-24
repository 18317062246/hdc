package com.hdc.service.handler;

import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.po.AuthorizedUser.AuthorizedUserPo;
import com.hdc.utils.ConstantUtils;
import com.hdc.utils.JwtUtils;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Configuration
@ToString
@Slf4j
public   class MyInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtInitProperties properties;

    /**
     * 在请求处理之前进行调用（Controller方法调用之前
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse httpServletResponse, Object o) throws Exception {
        String token = request.getHeader(ConstantUtils.TOKEN);
        String cityid = request.getHeader(ConstantUtils.CITYID);
        if (request.getRequestURI().equals("/AuthorizedUser/Login")) {
            return true;
        }
        if (StringUtils.isEmpty(token)) {
            token = request.getParameter(ConstantUtils.TOKEN);
            cityid = request.getParameter(ConstantUtils.CITYID);
        }
        if (StringUtils.isEmpty(token)) {
            throw new RuntimeException(ResultCode.TokenIsNull.getCode().toString());
        }
        if (StringUtils.isEmpty(cityid)) {
            throw new RuntimeException(ResultCode.CityIsNull.getCode().toString());
        }
        try {
            AuthorizedUserPo infoFromToken = JwtUtils.getInfoFromToken(token, properties.getPublicKey());
            if (infoFromToken == null) {
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
        }
        return true;

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {

    }
}