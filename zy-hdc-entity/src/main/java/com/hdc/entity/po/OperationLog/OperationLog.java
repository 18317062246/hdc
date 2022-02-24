package com.hdc.entity.po.OperationLog;

import lombok.Data;

import java.util.Date;

/**
 * 操作日志实体
 * */
@Data
public class OperationLog {
    /// <summary>
    /// 操作日志id
    /// </summary>
    public long operationID;

    /// <summary>
    /// 功能模块id
    /// </summary>
    public int moduleType;

    /// <summary>
    /// 功能模块名
    /// </summary>
    public String moduleTypeDesc;

    /// <summary>
    /// 操作项id
    /// </summary>
    public int operationItem;

    /// <summary>
    /// 操作项名
    /// </summary>
    public String operationItemDesc;

    /// <summary>
    /// 操作类型
    /// </summary>
    public int operationType;

    /// <summary>
    /// 操作类型名
    /// </summary>
    public String operationTypeDesc;

    /// <summary>
    /// 操作日志正文
    /// </summary>
    public String operationContent;

    /// <summary>
    /// 操作用户
    /// </summary>
    public String createUser;

    /// <summary>
    /// 操作日期
    /// </summary>
    public Date createTime;
}
