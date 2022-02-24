package com.hdc.entity.po.EnumItem;

import lombok.Data;

import java.util.Date;

/**
 * 枚举实体 CFG_EnumItem
 * */
@Data
public class EnumItem {
    /// <summary>
    /// 枚举项ID
    /// </summary>
    public int itemID;

    /// <summary>
    /// 枚举id
    /// </summary>
    public int enumID;

    /// <summary>
    /// 枚举项名
    /// </summary>
    public String itemName;

    /// <summary>
    ///
    /// </summary>
    public String itemNo;

    /// <summary>
    /// 枚举正则匹配
    /// </summary>
    public String itemValue;

    /// <summary>
    /// 顺序
    /// </summary>
    public int sequence;

    /// <summary>
    /// 用户工号
    /// </summary>
    public String userNo;

    /// <summary>
    /// 用户名
    /// </summary>
    public String userName;

    /// <summary>
    /// 是否标记删除
    /// </summary>
    public boolean isDelete;

    /// <summary>
    /// 创建时间
    /// </summary>
    public Date createTime;

    /// <summary>
    /// 更新时间
    /// </summary>
    public Date updateTime;

    /// <summary>
    /// 枚举英文名
    /// </summary>
    public String enumName;

    /// <summary>
    /// 枚举名
    /// </summary>
    public String enumDescription;

    /// <summary>
    /// 是否官网显示
    /// </summary>
    public boolean isShow;
}
