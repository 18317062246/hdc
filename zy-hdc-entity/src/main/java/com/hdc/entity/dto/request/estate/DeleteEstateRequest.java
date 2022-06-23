package com.hdc.entity.dto.request.estate;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*删除楼盘
**/
@Data
public class DeleteEstateRequest {
    /**
     * ID集合
     **/
    @ApiModelProperty(value = "ID集合", required = true)
    public List<Integer> ids;
    /**
     * 操作来源  楼盘框架操作传下 EstateFrame
     **/
    public String OperationSource;
}
