package com.hdc.entity.dto.request.store;


import com.hdc.entity.po.baseInfo.StorePo;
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
    public StorePo model;
}
