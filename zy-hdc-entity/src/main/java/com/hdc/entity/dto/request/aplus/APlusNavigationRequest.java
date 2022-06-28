package com.hdc.entity.dto.request.aplus;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * A+导航栏获取
 * */
@Data
public class APlusNavigationRequest implements Serializable {
    /**
     * A+用户id
     */
    @ApiModelProperty(value = " A+用户id", required = true)
    public String uId;

    /**
     * A+当前用户部门keyId
     */
    @ApiModelProperty(value = "A+当前用户部门keyId", required = true)
    public String departId;
    /**
     * 当前用户部门名称
     */
    @ApiModelProperty(value = "当前用户部门名称", required = true)
    public String departName;
    /**
     * 员工编号
     */
    @ApiModelProperty(value = "员工编号", required = true)
    public String staffNo;
    @ApiModelProperty(value = "员工名称", required = true)
    public String userName;
}