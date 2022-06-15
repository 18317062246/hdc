package com.hdc.entity.po.baseInfo;

import lombok.Data;

/**
 * 第三方验证
 * */
@Data
public class ThirdAuthorizedUserPo {
    /**
     * 工号
     */
    public String userNo;

    /**
     * 姓名
     */
    public String userName;

    public ThirdAuthorizedUserPo(String userNo, String userName) {
        this.userNo = userNo;
        this.userName = userName;
    }
}
