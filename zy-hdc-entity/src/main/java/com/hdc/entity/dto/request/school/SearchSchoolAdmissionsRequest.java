package com.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据学校ID获取招生简章
**/
@Data
public class SearchSchoolAdmissionsRequest {
    /**
     * 学校ID
     **/
    @ApiModelProperty(value = "学校ID", required = true)
    public Integer schoolID;
}