package com.hdc.entity.po.school;

import lombok.Data;

import java.util.Date;
import java.util.List;

/**
*学校实体
**/
@Data
public class SchoolPo {

    /**
     * 学校Id
     **/
    public Integer schoolID;

    /**
     * 学校名称
     **/
    public String schoolName;

    /**
     * 学校简称
     **/
    public String schoolShortName;

    /**
     * 学校地址
     **/
    public String schoolAddress;

    /**
     * 学校电话
     **/
    public String schoolTEL;

    /**
     * 板块ID
     **/
    public Integer gscopeID;

    /**
     * 板块名称
     **/
    public String gscopeName;

    /**
     * 行政区id
     **/
    public Integer districtID;

    /**
     * 行政区名称
     **/
    public String districtName;

    /**
     * 学校类型
     **/
    public Integer schoolType;

    /**
     * 学校等级
     **/
    public Integer schoolGrade;

    /**
     * 学校属性
     **/
    public Integer schoolProperty;

    /**
     * 学校特色
     **/
    public String schoolFeature;

    /**
     * 学校信息
     **/
    public String schoolInfo;

    /**
     * 学校图片路径
     **/
    public String schoolImgPath;

    /**
     * 学校图片路径
     **/
    public List<SchoolImagePo> schoolImgs;

    /**
     * 经度
     **/
    public Float longitudes;

    /**
     * 纬度
     **/
    public Float latitudes;

    /**
     * 创建时间（时间戳）
     **/
    public Date createTime;

    /**
     * 更新时间（时间戳）
     **/
    public Date updateTime;


    /**
     * 学校政策
     **/
    public String schoolPolicy;
    /**
     * 特殊政策
     **/
    public String specialPolicy;
}