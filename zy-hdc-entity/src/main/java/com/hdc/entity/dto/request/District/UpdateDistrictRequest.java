package com.hdc.entity.dto.request.District;

import com.hdc.entity.po.BaseInfo.DistrictPo;
import lombok.Data;

/**
 * 根据城市Id和行政区ID更新行政区信息
 * */
@Data
public class UpdateDistrictRequest {
    public DistrictPo model;
}
