package com.hdc.entity.dto.request.APlus;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * A+用户权限验证
 * */
@Data
public class APlusAuthorizedUserRequest {

    @ApiModelProperty(value = "工号", required = true)
    public String staffNo;

    @ApiModelProperty(value = "权限列表", required = true)
    public List<String> AuthorizationList;
}
