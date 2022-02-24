package com.hdc.entity.dto;

/// <summary>
/// Api返回状态码
/// </summary>
public enum ResultCode {
    /// <summary>
    /// 全局异常
    /// </summary>
    GlobalException(-2, "GlobalException"),
    /// <summary>
    /// 通用错误状态码
    /// </summary>
    Fail(-1, "Server error"),

    /// <summary>
    /// 通用成功状态码
    /// </summary>
    Success(0, null),


    /// <summary>
    /// 未授权
    /// </summary>
    Unauthorized(100, "Unauthorized"),
    /// <summary>
    /// 未授权
    /// </summary>
    TokenIsNull(101, "token is null"),
    /// <summary>
    /// 未授权
    /// </summary>
    CityIsNull(102, "cityid is null"),
    //服务异常
    SERVICE_ERROR(110, "service error"),
    //数据库处理异常
    SERVICE_DB_ERROR(110, "db service error"),

    /// <summary>
    /// 用户不存在
    /// </summary>
    ParameterVerificationFailed(103, "参数校验失败"),

    /// <summary>
    /// 用户不存在
    /// </summary>
    UserDoesNotExist (201, "用户不存在"),
    /// <summary>
    /// 用户名密码错误
    /// </summary>
    WrongUserMameAndPassword(202, "用户名密码错误"),
    /// <summary>
    /// 创建认证失败
    /// </summary>
    UserTokenCreateFail(203, "创建认证失败"),


    BusinessZoneNotFound(0x00000001, "地理片区未找到"),
    BusinessZoneExists(0x00000002, "地理片区名已存在"),
    BusinessZoneOutofDate(0x00000003, "地理片区已过期"),
    BusinessZoneIdListEmpty(0x00000004, "地理片区列表为空"),
    BusinessZoneNotDelete(0x00000005, "地理片区列表为空")
    ;












    private Integer code;
    private String message;

    private ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 根据code获取去value
     *
     * @param code
     * @return
     */
    public static ResultCode getMsgByCode(Integer code) {
        for (ResultCode resultCode : ResultCode.values()) {
            if (resultCode.getCode().equals(code)) {
                return resultCode;
            }
        }
        return null;
    }
    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
