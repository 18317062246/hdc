package com.hdc.entity.dto.request.third;

/**
*根据housekeyid 获取房间信息
**/
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.UUID;

@Data
public class GetHouseByHouseKeyIdRequest {
    /**
     * houseKeyId
     **/
    @JSONField(name = "housekeyid")
    public String housekeyid;
}
