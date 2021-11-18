package com.hdc.entity.dto.request;

import com.hdc.entity.dto.RequestBase;
import lombok.Data;

import java.io.Serializable;

/// <summary>
/// 根据用户信息查找用户
/// </summary>
@Data
public class AuthorizeUserLoginRequest {

    /// <summary>
    /// 城市Id
    /// </summary>
    public Integer cityId;
    /// <summary>
    /// 密码
    /// </summary>
    public String passWord;

    /// <summary>
    /// 用户工号
    /// </summary>
    public String staffNo;
}
