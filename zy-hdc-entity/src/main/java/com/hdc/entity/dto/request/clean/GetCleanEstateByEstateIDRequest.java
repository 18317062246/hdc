package com.hdc.entity.dto.request.clean;

import lombok.Data;

/**
*通过楼盘id获取楼盘详细信息
**/
@Data
public class GetCleanEstateByEstateIDRequest {
    /**
     * 楼盘id
     **/
    public Integer estateId;
}