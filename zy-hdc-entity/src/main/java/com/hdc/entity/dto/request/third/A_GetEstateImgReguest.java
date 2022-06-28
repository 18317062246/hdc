package com.hdc.entity.dto.request.third;

import lombok.Data;

import java.io.Serializable;

/**
 *根据楼盘id获取小区图 栋座图
 **/
@Data
public class A_GetEstateImgReguest implements Serializable {
    /**
     * 楼盘ID
     **/
    public String aPlusID;
}
