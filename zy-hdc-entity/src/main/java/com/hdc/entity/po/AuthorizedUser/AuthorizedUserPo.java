package com.hdc.entity.po.AuthorizedUser;

import lombok.Data;

/**
 * 登录员工信息
 * */
@Data
public class AuthorizedUserPo {
    /**
     * 工号
     * */
    public String userNo;

    /**
     * 姓名
     * */
    public String userName;

    /**
     * 密码
     * */
    public String passWord ;

    public AuthorizedUserPo( String userName,String userNo) {
        this.userNo = userNo;
        this.userName = userName;
    }

    public AuthorizedUserPo() {
    }
}
