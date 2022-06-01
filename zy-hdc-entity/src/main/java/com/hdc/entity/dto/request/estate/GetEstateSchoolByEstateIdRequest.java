package com.hdc.entity.dto.request.estate;

import lombok.Data;

/**
*根据楼盘id获取小区图 栋座图
**/
@Data
public class GetEstateSchoolByEstateIdRequest {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
}