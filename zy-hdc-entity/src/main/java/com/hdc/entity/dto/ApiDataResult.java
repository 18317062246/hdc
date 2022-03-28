package com.hdc.entity.dto;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.io.Serializable;

@Data
public  class ApiDataResult<T> implements Serializable {

    /**
     * 返回值 成功:<see cref="ResultCode.Success"/>
     * 其他值 查看具体约定<see cref="ResultCode"/>
     **/
    @JSONField(name = "ResultNo")
    private Integer resultNo;

    /**
     * 返回类型
     **/
    @JSONField(name = "result")
    private T result;

    /**
     * 描述
     **/
    @JSONField(name = "Message")
    private String message;

    /**
     * 总记录数
     **/
    @JSONField(name = "Total")
    public Integer total;

    public ApiDataResult() {
    }

    public ApiDataResult(Integer code, String message, T result) {
        this.resultNo = code;
        this.message = message;
        this.result = result;
    }

    /**
     * 成功
     **/
    public static <T> ApiDataResult<T> Success(T t) {
        return new ApiDataResult<T>(ResultCode.Success.getCode(), ResultCode.Success.getMessage(), t);
    }

    /**
     * 成功
     **/
    public static <T> ApiDataResult<T> Success(T t, String message) {
        return new ApiDataResult<T>(ResultCode.Success.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> ApiDataResult<T> Fail(String message, ResultCode resultNo, T t) {
        return new ApiDataResult<T>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <T> ApiDataResult<T> Fail(ResultCode resultNo, T t) {
        return new ApiDataResult<T>(resultNo.getCode(), resultNo.getMessage(), t);
    }

    /**
     * 失败
     **/
    public static <T> ApiDataResult<T> Fail(Integer code, String message, T t) {
        return new ApiDataResult<T>(code, message, t);
    }

    /**
     * 失败
     **/
    public static <Object> ApiDataResult<Object> FailObject(String message, ResultCode resultNo, Object t) {
        return new ApiDataResult<Object>(resultNo.getCode(), message, t);
    }

    /**
     * 失败
     **/
    public static <Object> ApiDataResult<Object> FailObject(ResultCode resultNo, Object t) {
        return new ApiDataResult<Object>(resultNo.getCode(), resultNo.getMessage(), t);
    }
}