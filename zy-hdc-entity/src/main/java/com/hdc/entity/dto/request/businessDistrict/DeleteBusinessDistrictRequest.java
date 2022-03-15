package com.hdc.entity.dto.request.businessDistrict;

import lombok.Data;

/**
 * 根据业务地理片区id删除业务地理片区信息
 * */
@Data
public class DeleteBusinessDistrictRequest {
    public Integer businessDistrictId;
}
