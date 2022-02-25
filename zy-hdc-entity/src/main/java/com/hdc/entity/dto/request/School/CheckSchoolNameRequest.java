package com.hdc.entity.dto.request.School;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*检查学校名是否存在
**/
@Data
public class CheckSchoolNameRequest {
    /**
     * 学校名
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public String schoolName;

    /**
     * 学校id
     **/
    public Integer schoolId;

    /**
     * 行政区id
     **/
    public Integer districtId;
}