package com.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class BatchRecoverHouseItemPoRequest {
    @JSONField(name = "houseKeyId")
    public String houseKeyId;
}