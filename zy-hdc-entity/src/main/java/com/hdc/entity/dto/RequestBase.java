package com.hdc.entity.dto;

import lombok.Data;
import org.springframework.beans.factory.annotation.Required;

/// <summary>
/// Request 基类
/// </summary>
@Data
public class RequestBase {
    /// <summary>
    /// 城市Id
    /// </summary>
    public Integer cityId;

    /// <summary>
    /// 用户工号
    /// </summary>
    public String token;
}
