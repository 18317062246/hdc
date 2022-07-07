package com.hdc.apidubbo.dto.request;

import lombok.Data;

import java.io.Serializable;

/**
 *根据楼盘id获取小区图 栋座图
 **/
@Data
public class HdcGetEstateImgReguest implements Serializable {
    /**
     * 楼盘ID
     **/
    public String aPlusID;
}
