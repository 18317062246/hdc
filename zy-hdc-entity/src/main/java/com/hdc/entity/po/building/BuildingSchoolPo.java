package com.hdc.entity.po.building;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 *栋座实体
 **/
@Data
public class BuildingSchoolPo {
    /**
     * 学校id
     **/
    public Integer schoolID;

    /**
     * 学校名称
     **/
    public String schoolName;

    /**
     * 栋座id
     **/
    public Long buildingID;
    /**
     * 栋座名称
     **/
    public String buildingName;

    /**
     * 创建时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
}