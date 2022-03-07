package com.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
*地铁线实体
**/
@Data
public class LinePo {

    /**
     * 地铁线ID
     **/
    public Integer lineID;

    /**
     * 城市ID
     **/
    public Integer cityID;

    /**
     * 城市名称
     **/
    public String cityName;

    /**
     * 地铁线名称
     **/
    public String lineName;

    /**
     * 顺序
     **/
    public Integer sequence;

    /**
     * 是否删除
     **/
    public Boolean isDelete;

    /**
     * 创建时间（时间戳）
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    public Date createTime;

    /**
     * 更新时间（时间戳）
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    public Date UpdateTime;
}