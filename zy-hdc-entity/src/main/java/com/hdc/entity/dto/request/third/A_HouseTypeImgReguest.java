package com.hdc.entity.dto.request.third;

import lombok.Data;

import java.util.UUID;

/**
*根据楼盘keyid或房间keyid 获取户型图
**/
@Data
public class A_HouseTypeImgReguest {
    /**
     * 楼盘keyid
     **/
    public UUID estateKeyId;

    /**
     * 房间keyid
     **/
    public UUID houseKeyId;
}