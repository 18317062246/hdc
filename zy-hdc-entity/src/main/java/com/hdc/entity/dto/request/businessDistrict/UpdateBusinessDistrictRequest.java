package com.hdc.entity.dto.request.businessDistrict;

import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 更新业务行政区
 * */
@Data
public class UpdateBusinessDistrictRequest implements Serializable {
    public BusinessDistrictPo model;
}
