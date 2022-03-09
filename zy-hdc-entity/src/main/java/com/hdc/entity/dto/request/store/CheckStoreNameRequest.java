package com.hdc.entity.dto.request.store;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*判断门店名是否重复
**/
@Data
public class CheckStoreNameRequest {
    /**
     * 门店名
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public String storeName;

    /**
     * 门店id
     **/
    public Integer storeId;

    /**
     * 城市ID
     **/
    public Integer cityID;
}