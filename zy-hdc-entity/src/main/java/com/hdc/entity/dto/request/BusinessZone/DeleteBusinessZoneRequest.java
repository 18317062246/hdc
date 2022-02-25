package com.hdc.entity.dto.request.BusinessZone;

import lombok.Data;

/**
 * 根据地理片区id删除地理片区信息
 * */
@Data
public class DeleteBusinessZoneRequest {
    public Integer zoneId;
}
