package com.hdc.web.handler;

import com.centaline.aplus.common.model.LoginUser;
import com.hdc.config.JwtInitProperties;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.utils.ConstantUtils;
import com.hdc.utils.JwtAService;
import com.hdc.utils.JwtUtils;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Configuration
@ToString
@Slf4j
public class MyInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtInitProperties properties;
    @Autowired
    private  JwtAService jwtAService;

    /**
     * 在请求处理之前进行调用（Controller方法调用之前
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse httpServletResponse, Object o) throws Exception {
        Cookie[] cookies = request.getCookies();
        if (request.getRequestURI().equals("/")) {
            httpServletResponse.sendRedirect("/login");
            return false;
        }
        String token = null;
        //A+ token
        String atoken = null;
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
                    token = cookie.getValue();
                }
                if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
                    atoken = cookie.getValue();
                }
            }
        }

        boolean isFlag = true;
        //hdc web 和 A+ token为空
        if (StringUtils.isEmpty(token) && StringUtils.isEmpty(atoken)) {
            //未登录自动跳转界面
            isFlag = false;
        } else {
            if(!StringUtils.isEmpty(atoken)) {
                if (!atoken.startsWith(properties.A_JWT_TOKEN_PREFIX)) {
                    isFlag = false;
                } else {
                    LoginUser user = jwtAService.getUserFromToken(atoken.replace(properties.A_JWT_TOKEN_PREFIX, ""));
                    if (user == null) {
                        isFlag = false;
                    }
                }
            }
            if(!StringUtils.isEmpty(token)) {
                try {
                    AuthorizedUserPo infoFromToken = JwtUtils.getInfoFromToken(token, properties.getPublicKey());
                    if (infoFromToken == null) {
                        isFlag = false;
                    }
                } catch (Exception ex) {
                    isFlag = false;
                }
            }
        }
        if (isFlag == false) {
            //未登录自动跳转界面
            httpServletResponse.sendRedirect("/login");
            return false;
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {

    }
}