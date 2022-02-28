package com.hdc.entity.po.enumItem;

import lombok.Data;

import java.util.Date;

/**
 * 枚举实体 CFG_EnumItem
 * */
@Data
public class EnumItemPo {
    /**
     * 枚举项ID
     * */
    public Integer itemID;

    /**
     * 枚举id
     * */
    public Integer enumID;

    /**
     * 枚举项名
     * */
    public String itemName;

    public String itemNo;

    /**
     * 枚举正则匹配
     * */
    public String itemValue;

    /**
     * 顺序
     * */
    public Integer sequence;

    /**
     * 用户工号
     * */
    public String userNo;

    /**
     * 用户名
     * */
    public String userName;

    /**
     * 是否标记删除
     * */
    public Boolean isDelete;

    /**
     * 创建时间
     * */
    public Date createTime;

    /**
     * 更新时间
     * */
    public Date updateTime;

    /**
     * 枚举英文名
     * */
    public String enumName;

    /**
     * 枚举名
     * */
    public String enumDescription;

    /**
     * 是否官网显示
     * */
    public Boolean isShow;
}
