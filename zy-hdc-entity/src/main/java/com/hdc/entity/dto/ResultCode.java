package com.hdc.entity.dto;

/**
*Api返回状态码
**/
public enum ResultCode {
    /**
    *全局异常
    **/
    GlobalException(-2, "GlobalException"),
    /**
    *通用错误状态码
    **/
    Fail(-1, "Server error"),

    /**
    *通用成功状态码
    **/
    Success(0, null),


    /**
    *未授权
    **/
    Unauthorized(100, "Unauthorized"),
    /**
    *未授权
    **/
    TokenIsNull(101, "token is null"),
    /**
    *未授权
    **/
    CityIsNull(102, "cityid is null"),
    //服务异常
    SERVICE_ERROR(110, "service error"),
    //数据库处理异常
    SERVICE_DB_ERROR(110, "db service error"),

    /**
    *用户不存在
    **/
    ParameterVerificationFailed(103, "参数校验失败"),

    /**
    *用户不存在
    **/
    UserDoesNotExist (201, "用户不存在"),
    /**
    *用户名密码错误
    **/
    WrongUserMameAndPassword(202, "用户名密码错误"),
    /**
    *创建认证失败
    **/
    UserTokenCreateFail(203, "创建认证失败"),


    BusinessZoneNotFound(0x00000001, "地理片区未找到"),
    BusinessZoneExists(0x00000002, "地理片区名已存在"),
    BusinessZoneOutofDate(0x00000003, "地理片区已过期"),
    BusinessZoneIdListEmpty(0x00000004, "地理片区列表为空"),
    BusinessZoneNotDelete(0x00000005, "地理片区列表为空"),



    BuildingStreetNotFound(0x00000001, "栋座街道关联未找到"),
    BuildingIdEmpty(0x00000002, "栋座ID为空"),
    BuildingStreetEmpty(0x00000003, "栋座街道关联为空"),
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
