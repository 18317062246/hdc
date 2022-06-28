package com.hdc.entity.dto.request.businessDistrict;

import com.hdc.entity.dto.BaseSearch;
import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加行政区搜索
 * */
@Data
public class SearchBusinessDistrictRequest  extends BaseSearch implements Serializable {
    public String businessDistrictName;
    public Integer cityID;
}