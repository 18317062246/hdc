package com.hdc.entity.dto.request.district;

import lombok.Data;

/**
 * 根据行政区ID删除行政区信息
 * */
@Data
public class DeleteDistrictByIdRequest {
    public Integer districtId;
}
