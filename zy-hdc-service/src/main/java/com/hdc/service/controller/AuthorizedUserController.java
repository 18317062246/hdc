package com.hdc.service.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.AuthorizeUserLoginRequest;
import com.hdc.entity.dto.request.GetAuthorizeUserByIdRequest;
import com.hdc.entity.dto.response.AuthorizedUserResponse;
import com.hdc.service.service.AuthorizedUserService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/// <summary>
/// 用户Service
/// </summary>
@Slf4j
@Controller
@RequestMapping("AuthorizedUser")
public class AuthorizedUserController {

    @Autowired
    private AuthorizedUserService authorizedUserService;

    @ApiOperation(value = "根据UserNo获取用户信息")
    @GetMapping("GetAuthorizeUserById")
    @ResponseBody
    public DataResult<AuthorizedUserResponse> Get(GetAuthorizeUserByIdRequest request) {
        return DataResult.Success(authorizedUserService.Get(request));
    }

    @ApiOperation(value = "根据UserNo获取用户信息")
    @PostMapping("Login")
    @ResponseBody
    public DataResult<String> Login(@RequestBody AuthorizeUserLoginRequest request) {
        String token = authorizedUserService.Login(request);
        if (StringUtils.isNotEmpty(token)) {
            return DataResult.Success(token);
        }
        return DataResult.Fail(ResultCode.WrongUserMameAndPassword, ResultCode.WrongUserMameAndPassword.getMessage());
    }
}