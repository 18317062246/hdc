package com.hdc.service.handler;

import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.third.A_AddHouseRequest;
import com.hdc.entity.dto.request.third.A_HouseTypeImgReguest;
import com.hdc.entity.dto.request.third.A_UpdateHouseRequest;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Configuration
@ToString
@Slf4j
public   class MyInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtInitProperties properties;

    private static List<String> returnUrl = Arrays.asList("/authorizeduser/login",
            "/json/reply/a_addhouserequest",
            "/json/reply/a_deletehouserequest",
            "/json/reply/a_lockhouserequest",
            "/json/reply/    /json/reply/a_housetypeimgreguest");


    /**
     * 在请求处理之前进行调用（Controller方法调用之前
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse httpServletResponse, Object o) throws Exception {
        String token = request.getHeader(ConstantUtils.TOKEN);
        String cityid = request.getHeader(ConstantUtils.CITYID);
        for (String str : returnUrl) {
            if (request.getRequestURI().toLowerCase(Locale.ROOT).contains(str)) {
                return true;
            }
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