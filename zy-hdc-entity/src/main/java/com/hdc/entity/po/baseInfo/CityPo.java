package com.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.sql.Date;

/**
 * 城市实体
 * */
@Data
public class CityPo implements Serializable {
    /**
     * ID
     * */
    public Integer  cityID;
    /**
     * cityName
     * */
    public String cityName;
    /**
     * cityCode
     * */
    public String cityCode;

    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT, timezone = "GMT+8")
    public Date createTime;
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT, timezone = "GMT+8")
    public Date updateTime;
}
