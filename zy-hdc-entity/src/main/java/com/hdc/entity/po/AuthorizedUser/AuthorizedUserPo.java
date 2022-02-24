package com.hdc.entity.po.AuthorizedUser;

import lombok.Data;

/// <summary>
/// 登录员工信息
/// </summary>
@Data
public class AuthorizedUserPo {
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

    public AuthorizedUserPo( String userName,String userNo) {
        this.userNo = userNo;
        this.userName = userName;
    }

    public AuthorizedUserPo() {
    }
}
