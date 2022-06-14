package com.hdc.entity.dto.request.third;

import lombok.Data;

/**
 *根据楼盘id获取小区图 栋座图
 **/
@Data
public class A_GetEstateImgReguest {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
}
