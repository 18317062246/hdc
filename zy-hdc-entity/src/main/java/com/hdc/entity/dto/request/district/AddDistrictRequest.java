package com.hdc.entity.dto.request.district;

import com.hdc.entity.po.baseInfo.DistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加行政区
 * */
@Data
public class AddDistrictRequest implements Serializable {
    public DistrictPo model;
}
