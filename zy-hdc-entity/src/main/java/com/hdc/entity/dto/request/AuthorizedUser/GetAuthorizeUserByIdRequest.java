package com.hdc.entity.dto.request.AuthorizedUser;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/*
 * 根据用户信息查找用户
 *  */
@Data
public class GetAuthorizeUserByIdRequest{

    /// <summary>
    /// 用户工号
    /// </summary>
    @ApiModelProperty(value = "用户工号",required = true)
    public String userNo;
}
