package com.hdc.entity.dto.request.EstateStreet;

import com.hdc.entity.po.Estate.EstateStreet;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*添加/修改/删除小区街道
**/
@Data
public class AddOrUpdateEstateStreetRequest {
    /**
     * 小区ID
     **/
    public Integer estateID;
    /**
     * 街道信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<EstateStreet> model;
}
