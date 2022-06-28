package com.hdc.web.controller;

import com.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.config.AppConfig;
import com.hdc.web.service.AuthorizedUserService;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.rpc.RpcContext;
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
    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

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
        DataResult<String> result = authorizedUserDubboService.login(request);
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
    public void logout(HttpServletRequest request, HttpServletResponse response) {
        request.getSession().invalidate();
        Cookie cookie = new Cookie(ConstantUtils.WEB_TOKEN,null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
    }

}
