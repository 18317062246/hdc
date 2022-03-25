package com.hdc.entity.dto.request.third;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;


/**
*根据楼盘keyid或房间keyid 获取户型图
**/
@Data
public class A_HouseTypeImgReguest {
    /**
     * 楼盘keyid
     **/
    @JSONField(name = "EstateKeyId")
    public String estateKeyId;

    /**
     * 房间keyid
     **/
    @JSONField(name = "HouseKeyId")
    public String houseKeyId;
    @JSONField(name = "UserNo")
    public String userNo;
    @JSONField(name = "UserName")
    public String userName;
}