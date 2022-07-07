package com.hdc.apidubbo.dto.request;

import lombok.Data;

import java.io.Serializable;


/**
*根据楼盘keyid或房间keyid 获取户型图
**/
@Data
public class HdcHouseTypeImgReguest implements Serializable {
    /**
     * 楼盘keyid
     **/
    public String estateKeyId;

    /**
     * 房间keyid
     **/
    public String houseKeyId;
    /**
     * A+ token
     **/
    public String aToken;
}