package com.hdc.entity.dto.request.school;

import lombok.Data;
/**
 *据SchoolID   GuideYear 查看招生简章是否存在
 **/
@Data
public class GetSchoolAdmissionsExistsRequest {
    /**
     * 学校ID
     **/
    public Integer schoolID;
    /**
     * 年份
     **/
    public Integer guideYear;
}