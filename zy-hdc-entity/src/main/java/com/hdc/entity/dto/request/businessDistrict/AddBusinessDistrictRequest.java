package com.hdc.entity.dto.request.businessDistrict;

import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import lombok.Data;

/**
 * 添加业务地理片区
 * */
@Data
public class AddBusinessDistrictRequest {
    public BusinessDistrictPo model;
}
