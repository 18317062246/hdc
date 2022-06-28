package com.hdc.service.dubbo.baseInfo;

import com.hdc.dubbo.impl.baseinfo.IEstateStreetDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.estateStreet.AddOrUpdateEstateStreetRequest;
import com.hdc.entity.dto.request.estateStreet.GetEstateStreetByEstateIdRequest;
import com.hdc.entity.po.estate.EstateStreetPo;
import com.hdc.service.service.baseInfo.EstateStreetService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IEstateStreetDubboService.class)
public class EstateStreetDubboService implements IEstateStreetDubboService {
    @Autowired
    private EstateStreetService estateStreetService;

    /**
     * 根据estateid查找街道关联信息
     */
    @Override
    public DataResult<List<EstateStreetPo>> getEstateStreetByEstateId(GetEstateStreetByEstateIdRequest request) {
        return DataResult.Success(estateStreetService.getEstateStreetByEstateId(request));
    }


    /**
     * 添加/修改/删除小区街道关联信息
     */
    @Override
    public DataResult<Integer> addOrUpdateEstateStreet(AddOrUpdateEstateStreetRequest request) {
        return DataResult.Success(estateStreetService.addOrUpdateEstateStreet(request));
    }
}