package com.hdc.entity.po;

import lombok.Data;

/// <summary>
/// 登录员工信息
/// </summary>
@Data
public class AuthorizedUserPo {

    /// <summary>
    /// 工号
    /// </summary>
    public String staffNo;

    /// <summary>
    /// 姓名
    /// </summary>
    public String userName;

    /// <summary>
    /// 密码
    /// </summary>
    public String passWord ;

    public AuthorizedUserPo( String userName,String staffNo) {
        this.staffNo = staffNo;
        this.userName = userName;
    }

    public AuthorizedUserPo() {
    }
}
