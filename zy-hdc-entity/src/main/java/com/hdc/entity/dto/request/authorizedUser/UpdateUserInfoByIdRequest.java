package com.hdc.entity.dto.request.authorizedUser;

import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import lombok.Data;
/**
 * 修改用户信息
 *  */
@Data
public class UpdateUserInfoByIdRequest {
    /**
     * 员工信息
     */
    public AuthorizedUserPo authorizedUserPo;
}
