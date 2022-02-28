package com.hdc.entity.dto.request.store;

import com.hdc.entity.po.baseInfo.StorePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加门店
**/
@Data
public class AddStoreRequest {
    /**
     * 门店信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public StorePo model;
}
