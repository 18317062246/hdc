package com.hdc.entity.po.baseInfo;

import lombok.Data;

import java.util.Date;

/**
*街道
**/
@Data
public class StreetPo {
    public Integer streetID;
    public Integer cityID;
    public Integer districtID;
    public String districtName;
    public Integer gscopeID;
    public String gscopeName;
    /**
     * 名称
     **/
    public String streetName;
    /**
     * 全拼音
     **/
    public String streetNameFullPY;
    public Integer sequence;
    public String createUserNo;
    public String createUserName;
    public String updateUserNo;
    public String updateUserName;
    /**
     * 创建时间(时间戳)
     **/
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    public Date updateTime;
    public Boolean isDelete;
}
