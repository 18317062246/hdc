package com.hdc.entity.dto.request.building;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
*修改栋座竣工年份
**/
@Data
public class UpdateBuildingCompleteYearRequest {
    /**
     * 栋座id
     **/
    @ApiModelProperty(value = "栋座id信息", required = true)
    public List<Long> buildingIds;

    /**
     * 竣工年份
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date completeYear;
}