package com.hdc.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public  class DataResult<T> implements Serializable {

    /// <summary>
    /// 返回值 成功:<see cref="ResultCode.Success"/>
    /// 其他值 查看具体约定<see cref="ResultCode"/>
    /// </summary>
    /// <value></value>
    @JsonProperty(value = "ResultNo")
    private Integer ResultNo;

    /// <summary>
    /// 返回类型
    /// </summary>
    @JsonProperty(value = "Result")
    private T Result;

    /// <summary>
    /// 描述
    /// </summary>
    @JsonProperty(value = "Message")
    private String Message;

    /// <summary>
    /// 总记录数
    /// </summary>
    @JsonProperty(value = "Total")
    public int Total;

    public DataResult() {
    }

    public DataResult(Integer code, String message, T result) {
        this.ResultNo = code;
        this.Message = message;
        this.Result = result;
    }

    /// <summary>
    /// 成功
    /// </summary>
    /// <typeparam name="T"></typeparam>
    /// <param name="t"></param>
    /// <param name="resultNo"></param>
    /// <param name="message"></param>
    /// <returns></returns>
    public static <T> DataResult<T> Success(T t) {
        return new DataResult<T>(ResultCode.Success.getCode(), ResultCode.Success.getMessage(), t);
    }

    /// <summary>
    /// 成功
    /// </summary>
    /// <typeparam name="T"></typeparam>
    /// <param name="t"></param>
    /// <param name="resultNo"></param>
    /// <param name="message"></param>
    /// <returns></returns>
    public static <T> DataResult<T> Success(T t, String message) {
        return new DataResult<T>(ResultCode.Success.getCode(), message, t);
    }

    /// <summary>
    /// 失败
    /// </summary>
    /// <typeparam name="T"></typeparam>
    /// <param name="message"></param>
    /// <param name="resultNo"></param>
    /// <param name="t"></param>
    /// <returns></returns>
    public static <T> DataResult<T> Fail(String message, ResultCode resultNo, T t) {
        return new DataResult<T>(resultNo.getCode(), message, t);
    }

    /// <summary>
    /// 失败
    /// </summary>
    /// <typeparam name="T"></typeparam>
    /// <param name="resultNo"></param>
    /// <param name="t"></param>
    /// <returns></returns>
    public static <T> DataResult<T> Fail(ResultCode resultNo, T t) {
        return new DataResult<T>(resultNo.getCode(), resultNo.getMessage(), t);
    }

    /// <summary>
    /// 失败
    /// </summary>
    /// <typeparam name="T"></typeparam>
    /// <param name="resultNo"></param>
    /// <param name="t"></param>
    /// <returns></returns>
    public static <T> DataResult<T> Fail(Integer code, String message, T t) {
        return new DataResult<T>(code, message, t);
    }

    /// <summary>
    /// 失败
    /// </summary>
    /// <param name="message"></param>
    /// <param name="resultNo"></param>
    /// <param name="t"></param>
    /// <returns></returns>
    public static <Object> DataResult<Object> FailObject(String message, ResultCode resultNo, Object t) {
        return new DataResult<Object>(resultNo.getCode(), message, t);
    }

    /// <summary>
    /// 失败
    /// </summary>
    /// <param name="resultNo"></param>
    /// <param name="t"></param>
    /// <returns></returns>
    public static <Object> DataResult<Object> FailObject(ResultCode resultNo, Object t) {
        return new DataResult<Object>(resultNo.getCode(), resultNo.getMessage(), t);
    }
}