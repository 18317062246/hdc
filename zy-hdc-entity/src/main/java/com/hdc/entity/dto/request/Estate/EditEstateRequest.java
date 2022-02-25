package com.hdc.entity.dto.request.Estate;

import com.hdc.entity.po.Estate.Estate;
import com.hdc.entity.po.Estate.EstateUplinkInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 *修改楼盘信息
 **/
@Data
public class EditEstateRequest {
    /**
     * 楼盘信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Estate model;

    /**
     * 楼盘表附加工商写字楼信息
     **/
    public EstateUplinkInfo uplinkInfo;
}