package com.hdc.entity.dto.request.school;

import lombok.Data;

import java.util.List;

/**
*学校搜索
**/
@Data
public class SearchSchoolRequest {

    /**
     * 学校名字匹配
     **/
    public String schoolNameMatch;

    /**
     * 行政区名
     **/
    public String districtNameMatch;

    /**
     * 行政区Id
     **/
    public Integer districId;

    /**
     * 板块Id
     **/
    public Integer gscopeId;

    /**
     * 学校等级
     **/
    public Integer schoolGrade;

    /**
     * 学校类型
     **/
    public List<Integer> schoolType;

    /**
     * 学校特色
     **/
    public String schoolFeature;

    /**
     * 学校排序方式
     * UpdateTimeDesc
     * UpdateTimeAsc
     * SchoolGradeDesc
     * SchoolGradeAsc
     **/
    public String orderByStr;
}