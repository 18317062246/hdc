package com.hdc.entity.po.school;

import lombok.Data;

import java.util.Date;

/**
*招生简章
**/
@Data
public class SchoolAdmissionsPo {
    /**
     * AdmissionsID
     **/
    public Integer admissionsID;
    /**
     * 学校ID
     **/
    public Integer schoolID;
    /**
     * 年份
     **/
    public Integer guideYear;
    /**
     * 年份
     **/
    public String guide;
    /**
     * 详情
     **/
    public String description;

    /**
     * 是否删除
     **/
    public Boolean isDelete;


    /**
     * 创建时间(时间戳)
     **/
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    public Date updateTime;
}
