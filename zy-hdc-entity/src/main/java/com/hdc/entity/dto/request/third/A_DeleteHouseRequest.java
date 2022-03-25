package com.hdc.entity.dto.request.third;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;
import java.util.UUID;

/**
*A+根据房源keyid删除房间
**/
@Data
public class A_DeleteHouseRequest {
    /**
     * 对应A+房间keyids
     **/
    @JSONField(name = "HouseKeyIds")
    public List<String> houseKeyIds;
    @JSONField(name = "UserNo")
    public String userNo;
    @JSONField(name = "UserName")
    public String userName;
}
