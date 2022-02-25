package com.hdc.entity.dto.request.School;

import lombok.Data;

/**
*根据Id获取学校信息
**/
@Data
public class GetSchoolByIdRequest {

    /**
     * 学校Id
     **/
    public Integer schoolId;
}