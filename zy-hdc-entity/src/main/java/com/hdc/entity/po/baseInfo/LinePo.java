package com.hdc.entity.po.baseInfo;

import lombok.Data;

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
     * 地铁线名称
     **/
    public String lineName;

    /**
     * 顺序
     **/
    public Integer sequence;

    /**
     * 创建时间（时间戳）
     **/
    public Date createTime;

    /**
     * 更新时间（时间戳）
     **/
    public Date UpdateTime;
}