package com.hdc.entity.dto.response;

import lombok.Data;

/// <summary>
/// 登录员工信息
/// </summary>
@Data
public class AuthorizedUserResponse {

    /// <summary>
    /// 工号
    /// </summary>
    public String userNo;

    /// <summary>
    /// 姓名
    /// </summary>
    public String userName;

    /// <summary>
    /// 密码
    /// </summary>
    public String passWord ;
}
