package com.hdc.service.service.baseInfo;

import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.hdc.entity.dto.request.authorizedUser.GetAuthorizeUserByIdRequest;
import com.hdc.entity.dto.request.authorizedUser.UpdateUserInfoByIdRequest;
import com.hdc.entity.dto.response.AuthorizedUserResponse;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.service.config.ServiceAppConfig;
import com.hdc.service.dao.baseInfo.AuthorizedUserDao;
import com.hdc.utils.JwtUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 用户相关服务
 * */
@Service
public class AuthorizedUserService {

    @Autowired
    private AuthorizedUserDao authorizedUserDao;
    @Autowired
    private JwtInitProperties properties;
    @Autowired
    private ServiceAppConfig serviceAppConfig;

    /**
    * 获取用户信息
    * */
    public AuthorizedUserResponse getAuthorizeUserById(GetAuthorizeUserByIdRequest request) {
        String ss=null;
        if(ss.equals("a")){

        }
        AuthorizedUserResponse response = new AuthorizedUserResponse();
        AuthorizedUserPo data = authorizedUserDao.getById(request.getUserNo());
        if (data == null) {
            return null;
        }
        data.passWord=null;
        BeanUtils.copyProperties(data, response);
        return response;
    }
    /**
    * 用户登录
    * */
    public String login(AuthorizeUserLoginRequest request) {
        String s=null;
        if(s.equals("s")){

        }
        if(serviceAppConfig.verifyPermission)
        {
            throw new RuntimeException(ResultCode.LoginAddressError.getCode().toString());
        }
        if (StringUtils.isEmpty(request.getUserNo())) {
            throw new RuntimeException(ResultCode.UserDoesNotExist.getCode().toString());
        }
        AuthorizedUserPo data = authorizedUserDao.getById(request.getUserNo());
        if (data == null) {
            throw new RuntimeException(ResultCode.UserDoesNotExist.getCode().toString());
        }
        if (!data.passWord.equals((request.passWord))) {
            throw new RuntimeException(ResultCode.WrongUserMameAndPassword.getCode().toString());
        }
        String token = null;
        // 生成token
        try {
            token = JwtUtils.generateToken(data, properties.getSecret(), properties.getExpire());
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.UserTokenCreateFail.getCode().toString());
        }
        return token;
    }

    /**
    * 修改用户信息
    * */
    public Boolean  updateUserInfoById(@RequestBody UpdateUserInfoByIdRequest request) {
        if(request.authorizedUserPo==null || !StringUtils.isNotEmpty(request.getAuthorizedUserPo().getUserNo())){
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer result = authorizedUserDao.updateById(request.getAuthorizedUserPo());
        if(result>0)
        {
            return  true;
        }
        return  false;
    }
}