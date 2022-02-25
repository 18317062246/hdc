package com.hdc.entity.dto.request.School;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*获取学校图片信息
**/
@Data
public class GetSchoolImageBySchoolIdRequest {
    /**
     * 学校ID
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer schoolID;
}