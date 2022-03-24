package com.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * A+字典刷新
 * */
@Data
public class SystemParameterRefreshRequestPo {
    @JSONField(name = "CorporationKeyId")
    public String corporationKeyId;
}
