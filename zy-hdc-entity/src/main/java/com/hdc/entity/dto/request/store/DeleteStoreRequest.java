package com.hdc.entity.dto.request.store;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据门店id删除门店
**/
@Data
public class DeleteStoreRequest {
    /**
     * 门店id
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Integer storeId;
}
