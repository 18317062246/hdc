package com.hdc.entity.po.building;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import com.hdc.entity.po.school.SchoolPo;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 *栋座实体
 **/
@Data
public class BuildingSchoolPo  extends SchoolPo implements Serializable {
    /**
     * 楼盘ID
     **/
    public Integer estateID;
    /**
     * 栋座ID
     **/
    public Long buildingID;
    /**
     * 栋座名称
     **/
    public String buildingName;
}