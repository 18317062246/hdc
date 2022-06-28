package com.hdc.dubbo.impl.baseinfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.estateStreet.AddOrUpdateEstateStreetRequest;
import com.hdc.entity.dto.request.estateStreet.GetEstateStreetByEstateIdRequest;
import com.hdc.entity.po.estate.EstateStreetPo;

import java.util.List;

/**
 * 小区街道
 * */
public interface IEstateStreetDubboService {
    /**
     * 根据estateid查找街道关联信息
     */
    DataResult<List<EstateStreetPo>> getEstateStreetByEstateId(GetEstateStreetByEstateIdRequest request);

    /**
     * 添加/修改/删除小区街道关联信息
     */
    DataResult<Integer> addOrUpdateEstateStreet(AddOrUpdateEstateStreetRequest request);
}