package com.hdc.entity.dto.request.authorizedUser;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 根据用户信息查找用户
 * */
@Data
public class AuthorizeUserLoginRequest {
    /**
     * 密码
     * */
    @ApiModelProperty(value = "密码",required = true)
    public String passWord;

    /**
     * 用户工号
     * */
    @ApiModelProperty(value = "用户工号",required = true)
    public String userNo;
}
