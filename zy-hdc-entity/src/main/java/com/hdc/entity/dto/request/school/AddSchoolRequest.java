package com.hdc.entity.dto.request.school;

import com.hdc.entity.po.school.SchoolPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加学校
**/@Data

public class AddSchoolRequest {
    /**
     * 学校信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public SchoolPo model;
}