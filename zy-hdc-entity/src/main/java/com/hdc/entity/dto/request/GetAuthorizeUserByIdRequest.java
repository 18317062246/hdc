package com.hdc.entity.dto.request;

import com.hdc.entity.dto.RequestBase;

/// <summary>
/// 根据用户信息查找用户
/// </summary>
public class GetAuthorizeUserByIdRequest  extends RequestBase {

    /// <summary>
    /// 用户工号
    /// </summary>
    public String userNo;
}
