package com.hdc.entity.dto.request.BusinessZone;

import com.hdc.entity.po.BaseInfo.BusinessZonePo;
import lombok.Data;

/**
 * 添加地理片区
 * */
@Data
public class AddBusinessZoneRequest {
    public BusinessZonePo model;
}
