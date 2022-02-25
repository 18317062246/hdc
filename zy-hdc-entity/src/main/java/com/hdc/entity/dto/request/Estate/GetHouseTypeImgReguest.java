package com.hdc.entity.dto.request.Estate;

import lombok.Data;

/**
*根据楼盘id获取户型图
**/
@Data
public class GetHouseTypeImgReguest {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
}