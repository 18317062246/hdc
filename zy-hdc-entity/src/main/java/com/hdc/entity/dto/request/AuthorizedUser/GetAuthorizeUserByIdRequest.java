package com.hdc.entity.dto.request.AuthorizedUser;

import lombok.Data;

/*
 * 根据用户信息查找用户
 *  */
@Data
public class GetAuthorizeUserByIdRequest{

    /// <summary>
    /// 用户工号
    /// </summary>
    public String userNo;
}
