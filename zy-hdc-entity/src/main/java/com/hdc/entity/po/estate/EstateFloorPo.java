package com.hdc.entity.po.estate;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
*楼层表
**/
@Data
public class EstateFloorPo {
    public Integer floorID;
    public Long buildingID;
    /**
     * 楼层
     **/
    public Integer floor;
    /**
     * 楼层名称
     **/
    public String floorName;
    /**
     * 检索楼层
     **/
    public String searchFloor;
    /**
     * 楼层描述
     **/
    public String floorDESC;
    /**
     * 物业用途
     **/
    public Integer propertyUsage;
    /**
     * 层高
     **/
    public BigDecimal floorHight;
    /**
     * 楼层面积
     **/
    public BigDecimal floorArea;
    /**
     * 管理费
     **/
    public String propertyManagementFee;
    /**
     * 承重描述
     **/
    public String bearingDESC;
    public String createUserNo;
    public String createUserName;
    public String updateUserNo;
    public String updateUserName;

    /**
     * 创建时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
    public Boolean isDelete;
}