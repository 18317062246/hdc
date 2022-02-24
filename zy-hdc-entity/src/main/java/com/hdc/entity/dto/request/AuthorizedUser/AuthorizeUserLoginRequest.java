package com.hdc.entity.dto.request.AuthorizedUser;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
* 根据用户信息查找用户
*  */
@Data
public class AuthorizeUserLoginRequest {
    /// <summary>
    /// 密码
    /// </summary>
    @ApiModelProperty(value = "密码",required = true)
    public String passWord;

    /// <summary>
    /// 用户工号
    /// </summary>
    @ApiModelProperty(value = "用户工号",required = true)
    public String userNo;
}
