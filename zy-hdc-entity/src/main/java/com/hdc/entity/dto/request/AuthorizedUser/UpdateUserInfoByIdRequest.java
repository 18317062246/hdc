package com.hdc.entity.dto.request.AuthorizedUser;

import com.hdc.entity.po.AuthorizedUser.AuthorizedUserPo;
import lombok.Data;
/*
 * 修改用户信息
 *  */
@Data
public class UpdateUserInfoByIdRequest {
    /*
     * 员工信息
     *  */
    public AuthorizedUserPo authorizedUserPo;
}
