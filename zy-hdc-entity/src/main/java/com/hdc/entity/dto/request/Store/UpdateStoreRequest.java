package com.hdc.entity.dto.request.Store;


import com.hdc.entity.po.BaseInfo.Store;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*根据门店id修改门店信息
**/
@Data
public class UpdateStoreRequest {
    /**
     * 门店信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public Store model;
}
