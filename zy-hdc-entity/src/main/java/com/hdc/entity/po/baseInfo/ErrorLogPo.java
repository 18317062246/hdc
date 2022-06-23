package com.hdc.entity.po.baseInfo;

import lombok.Data;

/**
 * 错误日志
 * */
@Data
public class ErrorLogPo {
    public String operationName;
    public String request;
    public String exception;
    public String stacktrace;
    public String clientIP;
    public String machineName;
    public String cityCode;
}
