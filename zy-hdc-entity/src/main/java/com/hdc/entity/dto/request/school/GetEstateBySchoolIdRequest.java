package com.hdc.entity.dto.request.school;

import lombok.Data;

/**
*根据学校id搜索对应楼盘
**/
@Data
public class GetEstateBySchoolIdRequest {
    /**
     * 学校id
     **/
    public Integer schoolId;
}
