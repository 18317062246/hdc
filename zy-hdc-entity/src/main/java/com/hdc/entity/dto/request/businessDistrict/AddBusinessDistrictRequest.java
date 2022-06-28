package com.hdc.entity.dto.request.businessDistrict;

import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加业务行政区
 * */
@Data
public class AddBusinessDistrictRequest implements Serializable {
    public BusinessDistrictPo model;
}
