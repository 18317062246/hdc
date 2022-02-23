package com.hdc.service.service;

import com.hdc.auth.AuthUserUtils;
import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.AuthorizedUser.AuthorizeUserLoginRequest;
import com.hdc.entity.dto.request.AuthorizedUser.GetAuthorizeUserByIdRequest;
import com.hdc.entity.dto.request.AuthorizedUser.UpdateUserInfoByIdRequest;
import com.hdc.entity.dto.response.AuthorizedUserResponse;
import com.hdc.entity.po.AuthorizedUserPo;
import com.hdc.service.dao.AuthorizedUserDao;
import com.hdc.utils.JwtUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

/// <summary>
/// 用户相关服务
/// </summary>
@Service
public class AuthorizedUserService {

    @Autowired
    private AuthorizedUserDao authorizedUserDao;
    @Autowired
    private JwtInitProperties properties;
    @Autowired
    private AuthUserUtils authUserUtils;

    /*
    * 获取用户信息
    * */
    public AuthorizedUserResponse getAuthorizeUserById(GetAuthorizeUserByIdRequest request) {
        AuthorizedUserResponse response = new AuthorizedUserResponse();
        AuthorizedUserPo po = new AuthorizedUserPo();
        BeanUtils.copyProperties(request, po);
        AuthorizedUserPo data = authorizedUserDao.getById(po);
        if (data == null) {
            return null;
        }
        data.passWord=null;
        BeanUtils.copyProperties(data, response);
        return response;
    }
    /*
    * 用户登录
    * */
    public String login(AuthorizeUserLoginRequest request) {
        AuthorizedUserPo po = new AuthorizedUserPo();
        BeanUtils.copyProperties(request, po);
        if(StringUtils.isEmpty(po.getUserNo()))
        {
            throw new RuntimeException(ResultCode.UserDoesNotExist.getCode().toString());
        }
        AuthorizedUserPo data = authorizedUserDao.getById(po);
        if (data == null) {
            throw new RuntimeException(ResultCode.UserDoesNotExist.getCode().toString());
        }
        if (!data.passWord.equals((request.passWord))) {
            throw new RuntimeException(ResultCode.WrongUserMameAndPassword.getCode().toString());
        }
        String token = null;
        // 生成token
        try {
            token = JwtUtils.generateToken(data, properties.getPrivateKey(), properties.getExpire());
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.UserTokenCreateFail.getCode().toString());
        }
        return token;
    }

    /*
    * 修改用户信息
    * */
    public boolean  updateUserInfoById(@RequestBody UpdateUserInfoByIdRequest request) {
        if(request.authorizedUserPo==null || !StringUtils.isNotEmpty(request.getAuthorizedUserPo().getUserNo())){
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        int result = authorizedUserDao.updateById(request.getAuthorizedUserPo().getUserNo(),request.getAuthorizedUserPo());
        if(result>0)
        {
            return  true;
        }
        return  false;
    }
}