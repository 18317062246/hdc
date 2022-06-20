package com.hdc.service.utils;

import com.centaline.aplus.common.model.LoginUser;
import com.centaline.aplus.securitycenter.user.dto.LoginUserRpcDto;
import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.service.service.dubbo.JwtAService;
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
    @Autowired
    private JwtAService jwtAService;

    /**
     * 获取当前用户信息
     */
    public AuthorizedUserPo getCurrentUserInfo() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader(ConstantUtils.WEB_TOKEN);
        String atoken = request.getHeader(ConstantUtils.A_TOKEN);
        if (StringUtils.isEmpty(token) && StringUtils.isEmpty(atoken)) {
            token = request.getParameter(ConstantUtils.WEB_TOKEN);
        }
        if (StringUtils.isEmpty(token)) {
            Cookie[] cookies = request.getCookies();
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
        }
        if (StringUtils.isEmpty(token)) {
            token = request.getParameter(ConstantUtils.WEB_TOKEN);
        }

        if (StringUtils.isEmpty(token) && StringUtils.isEmpty(atoken)) {
            throw new RuntimeException(ResultCode.TokenIsNull.getCode().toString());
        }
        AuthorizedUserPo infoFromToken = null;
        try {
            if(!StringUtils.isEmpty(token)) {
                infoFromToken = JwtUtils.getInfoFromToken(token, properties.getPublicKey());
            }
            if(!StringUtils.isEmpty(atoken)) {
                LoginUserRpcDto loginUser=jwtAService.getUserFromToken(atoken.replace(properties.A_JWT_TOKEN_PREFIX,""));
               if(loginUser!=null) {
                   infoFromToken = new AuthorizedUserPo();
                   infoFromToken.setUserNo(loginUser.getEmployeeNo());
                   infoFromToken.setUserName(loginUser.getEmployeeName());
                   infoFromToken.setUserKeyId(loginUser.getUserKeyId());
                   infoFromToken.setRoleKeyId(loginUser.getRoleKeyId());
                   infoFromToken.setCorporationKeyId(loginUser.getCorporationKeyId());
                   infoFromToken.setDepartmentKeyId(loginUser.getDepartmentKeyId());
               }
            }
            if (infoFromToken == null) {
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
        }
        return infoFromToken;
    }
}
