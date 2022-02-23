package com.hdc.entity.dto.response;

import lombok.Data;
/*
 * 登录员工信息
 *  */
@Data
public class AuthorizedUserResponse {
    /*
     * 工号
     *  */
    public String userNo;

    /*
     * 姓名
     *  */
    public String userName;
}
