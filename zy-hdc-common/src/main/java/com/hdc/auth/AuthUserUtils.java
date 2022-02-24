package com.hdc.auth;

import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.po.AuthorizedUser.AuthorizedUserPo;
import com.hdc.utils.ConstantUtils;
import com.hdc.utils.JwtUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

/*
* 获取当前用户
* */
@Component
public class AuthUserUtils {
    @Autowired
    private JwtInitProperties properties;

    public  int getCurrentCityId(){
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String cityId = request.getHeader(ConstantUtils.CITYID);
        if(StringUtils.isNotEmpty(cityId)){
            return Integer.parseInt(cityId);
        }
        if (StringUtils.isEmpty(cityId)) {
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals(ConstantUtils.TOKEN)) {
                        cityId = cookie.getValue();
                        break;
                    }
                }
            }
            if(StringUtils.isNotEmpty(cityId)){
                return Integer.parseInt(cityId);
            }
        }
        throw new RuntimeException(ResultCode.CityIsNull.getCode().toString());
    }
    /**
     * 获取当前用户信息
     * */
    public  AuthorizedUserPo getCurrentUserInfo() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader(ConstantUtils.TOKEN);
        if (StringUtils.isEmpty(token)) {
            token = request.getParameter(ConstantUtils.TOKEN);
        }
        if (StringUtils.isEmpty(token)) {
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals(ConstantUtils.TOKEN)) {
                        token = cookie.getValue();
                        break;
                    }
                }
            }
        }
        if (StringUtils.isEmpty(token)) {
            throw new RuntimeException(ResultCode.TokenIsNull.getCode().toString());
        }
        AuthorizedUserPo infoFromToken = null;
        try {
            infoFromToken = JwtUtils.getInfoFromToken(token, properties.getPublicKey());
            if (infoFromToken == null) {
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
        }
        return infoFromToken;
    }
}
