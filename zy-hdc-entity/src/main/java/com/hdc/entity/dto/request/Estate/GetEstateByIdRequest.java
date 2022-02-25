package com.hdc.entity.dto.request.Estate;

import lombok.Data;
/**
 *根据楼盘id 获取楼盘信息
 **/
@Data
public class GetEstateByIdRequest {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
    /**
     * 是否包含栋座学校
     **/
    public Boolean containsBuildingSchool;
}
