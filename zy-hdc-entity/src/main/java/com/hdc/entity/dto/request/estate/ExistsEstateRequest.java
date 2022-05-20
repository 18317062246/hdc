package com.hdc.entity.dto.request.estate;

import lombok.Data;
/**
 *判断楼盘是否存在 存在true  不存在false
 **/
@Data
public class ExistsEstateRequest {
    /**
     * 城市ID
     **/
    public Integer cityID;
    /**
     * 城区id
     **/
    public Integer districtID;

    /**
     * 楼盘名称
     **/
    public String estateName;

    /**
     * 排除当前楼盘id
     **/
    public Integer estateID;
}