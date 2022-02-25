package com.hdc.entity.dto.request.Estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 *批量转移楼盘区域
 **/
@Data
public class TransferEstateRequest {
    /**
     * 楼盘信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Integer> ids;

    /**
     * 地理片区id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer zoneID;

    /**
     * 板块id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer gscopeID;
}
