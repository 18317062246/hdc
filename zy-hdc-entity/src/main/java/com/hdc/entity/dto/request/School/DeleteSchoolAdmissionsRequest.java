package com.hdc.entity.dto.request.School;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据ID删除招生简章
**/
@Data
public class DeleteSchoolAdmissionsRequest {
    /**
     * ID
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer admissionsID;
}