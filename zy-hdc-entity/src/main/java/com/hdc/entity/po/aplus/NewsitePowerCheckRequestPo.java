package com.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class NewsitePowerCheckRequestPo {
    @JSONField(name = "EmployeeNo")
    public String employeeNo;
    @JSONField(name = "PowerKey")
    public String powerKey;
    @JSONField(name = "CorporationKeyId")
    public String corporationKeyId;
    @JSONField(name = "CityName")
    public String cityName;
}