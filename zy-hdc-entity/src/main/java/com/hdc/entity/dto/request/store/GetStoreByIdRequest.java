package com.hdc.entity.dto.request.store;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据门店id查找门店信息
**/
@Data
public class GetStoreByIdRequest {
    /**
     * 门店id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer storeId;
}