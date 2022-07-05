package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.config.AppConfig;
import com.hdc.web.service.AuthorizedUserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("User")
public class UserController {
    @Autowired
    private AuthorizedUserService authorizedUserService;
    @Resource
    private AppConfig appConfig;

    /**
     * 用户登录
     *
     * @return
     */
    @PostMapping("/Login")
    @ResponseBody
    public DataResult<String> UserLogin(@RequestBody AuthorizeUserLoginRequest request, HttpServletResponse response) {
        DataResult<String> result = authorizedUserService.Login(request);

        if (result.getResultNo() == 0 && StringUtils.isNotEmpty(result.getResult())) {
            Cookie cookie = new Cookie(ConstantUtils.WEB_TOKEN, result.getResult());
            cookie.setMaxAge(appConfig.getCookieMaxAge());
            cookie.setPath("/");
            cookie.setHttpOnly(true);
            cookie.setSecure(appConfig.isCookieSecure());
            response.addCookie(cookie);
        }
        return result;
    }

    @PostMapping("/logout")
    @ResponseBody
    public DataResult<String> logout(HttpServletRequest request, HttpServletResponse response) {
        DataResult<String> result = new DataResult<String>();
        request.getSession().invalidate();
        Cookie cookie = new Cookie(ConstantUtils.A_TOKEN,null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        Cookie cookie1 = new Cookie(ConstantUtils.WEB_TOKEN,null);
        cookie1.setMaxAge(0);
        cookie1.setPath("/");
        response.addCookie(cookie1);
        result.setResult(appConfig.getLoginUrl());
        return result;
    }

}
