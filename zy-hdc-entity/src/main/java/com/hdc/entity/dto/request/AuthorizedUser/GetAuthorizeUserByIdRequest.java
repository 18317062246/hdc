package com.hdc.entity.dto.request.AuthorizedUser;

import com.hdc.entity.dto.RequestBase;
import lombok.Data;

/// <summary>
/// 根据用户信息查找用户
/// </summary>
@Data
public class GetAuthorizeUserByIdRequest  extends RequestBase {

    /// <summary>
    /// 用户工号
    /// </summary>
    public String userNo;
}
