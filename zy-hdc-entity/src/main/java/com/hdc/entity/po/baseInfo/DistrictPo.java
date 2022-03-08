package com.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 行政区实体
 * */
@Data
public class DistrictPo {
    /**
     * 行政区id
     */
    public Integer DistrictID;

    /**
     * 行政区名字
     */
    public String DistrictName;

    /**
     * 经度
     */
    public Float Longitudes;

    /**
     * 纬度
     */
    public Float Latitudes;

    /**
     * 顺序
     */
    public Integer Sequence;

    /**
     * 是否官网显示
     */
    public Boolean ShowInWeb;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
}
