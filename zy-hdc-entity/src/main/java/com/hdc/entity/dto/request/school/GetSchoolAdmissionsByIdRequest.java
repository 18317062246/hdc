package com.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据ID获取招生简章
**/
@Data
public class GetSchoolAdmissionsByIdRequest {
    /**
     * ID
     **/
    @ApiModelProperty(value = "ID", required = true)
    public Integer admissionsID;
}