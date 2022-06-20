package com.hdc.entity.vo;

import lombok.Data;

@Data
public class HeadView {
    /**
     * 工号
     */
    public String userNo;

    /**
     * 姓名
     */
    public String userName;


    /**
     * 用户ID
     */
    public String userKeyId;
    /**
     * 角色ID
     */
    public String roleKeyId;
    private String departmentKeyId;
    private String corporationKeyId;

    /**
     * 密码
     */
    public String passWord;
}
