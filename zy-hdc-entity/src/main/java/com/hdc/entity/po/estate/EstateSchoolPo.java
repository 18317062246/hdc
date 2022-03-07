package com.hdc.entity.po.estate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
*学校对应楼盘实体
**/
@Data
public class EstateSchoolPo {

    /**
     * 学校id
     **/
    public Integer schoolID;

    /**
     * 学校名称
     **/
    public String schoolName;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 楼盘名称
     **/
    public String estateName;

    /**
     * 创建时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
}