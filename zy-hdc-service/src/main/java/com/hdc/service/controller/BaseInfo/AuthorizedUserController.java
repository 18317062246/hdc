package com.hdc.service.controller.BaseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.AuthorizedUser.AuthorizeUserLoginRequest;
import com.hdc.entity.dto.request.AuthorizedUser.GetAuthorizeUserByIdRequest;
import com.hdc.entity.dto.request.AuthorizedUser.UpdateUserInfoByIdRequest;
import com.hdc.entity.dto.response.AuthorizedUserResponse;
import com.hdc.service.service.BaseInfo.AuthorizedUserService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/*
* 用户
* */
@Slf4j
@Controller
@RequestMapping("AuthorizedUser")
public class AuthorizedUserController {

    @Autowired
    private AuthorizedUserService authorizedUserService;

    @ApiOperation(value = "根据UserNo获取用户信息")
    @PostMapping("GetAuthorizeUserById")
    @ResponseBody
    public DataResult<AuthorizedUserResponse> getAuthorizeUserById(@RequestBody GetAuthorizeUserByIdRequest request) {
        return DataResult.Success(authorizedUserService.getAuthorizeUserById(request));
    }

    @ApiOperation(value = "用户登录，返回token")
    @PostMapping("Login")
    @ResponseBody
    public DataResult<String> login(@RequestBody AuthorizeUserLoginRequest request) {
        String token = authorizedUserService.login(request);
        if (StringUtils.isNotEmpty(token)) {
            return DataResult.Success(token);
        }
        return DataResult.Fail(ResultCode.WrongUserMameAndPassword, ResultCode.WrongUserMameAndPassword.getMessage());
    }

    @ApiOperation(value = "修改用户信息")
    @PostMapping("UpdateUserInfoById")
    @ResponseBody
    public DataResult<Boolean> updateUserInfoById(@RequestBody UpdateUserInfoByIdRequest request) {
        return DataResult.Success(authorizedUserService.updateUserInfoById(request));
    }
}