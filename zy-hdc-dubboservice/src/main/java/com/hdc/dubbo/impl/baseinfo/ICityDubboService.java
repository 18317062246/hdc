package com.hdc.dubbo.impl.baseinfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.city.GetAllCityInfoRequest;
import com.hdc.entity.po.baseInfo.CityPo;

import java.util.List;

public interface ICityDubboService {
    /**
     * 城市搜索
     */
    DataResult<List<CityPo>> getAllCityInfo(GetAllCityInfoRequest request);
}
