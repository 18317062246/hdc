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
    public String passWord;

    /// <summary>
    /// 用户工号
    /// </summary>
    public String userNo;
}
