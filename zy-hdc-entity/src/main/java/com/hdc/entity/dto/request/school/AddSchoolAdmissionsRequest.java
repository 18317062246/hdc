package com.hdc.entity.dto.request.school;

import com.hdc.entity.po.school.SchoolAdmissionsPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*新增学校招生简章
**/
@Data
public class AddSchoolAdmissionsRequest {
    /**
     * 招生简章信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public SchoolAdmissionsPo model;
}