package com.hdc.service.dubbo.baseInfo;

import com.hdc.dubbo.impl.baseinfo.ICityDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.city.GetAllCityInfoRequest;
import com.hdc.entity.po.baseInfo.CityPo;
import com.hdc.service.service.baseInfo.CityService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = ICityDubboService.class)
public class CityDubboService  implements  ICityDubboService {
    @Autowired
    private CityService cityService;

    @Override
    public DataResult<List<CityPo>> getAllCityInfo(GetAllCityInfoRequest request) {
        return DataResult.Success(cityService.getAll());
    }
}