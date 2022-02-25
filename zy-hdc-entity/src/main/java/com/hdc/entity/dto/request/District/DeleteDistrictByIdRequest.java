package com.hdc.entity.dto.request.District;

import lombok.Data;

/**
 * 根据行政区ID删除行政区信息
 * */
@Data
public class DeleteDistrictByIdRequest {
    public Integer districtId;
}
