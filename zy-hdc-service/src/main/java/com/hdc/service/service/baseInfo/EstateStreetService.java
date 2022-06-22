package com.hdc.service.service.baseInfo;

import com.hdc.entity.dto.request.estateStreet.AddOrUpdateEstateStreetRequest;
import com.hdc.entity.dto.request.estateStreet.GetEstateStreetByEstateIdRequest;
import com.hdc.entity.po.estate.EstateStreetPo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 小区街道Service
 * */
@Service
public class EstateStreetService {

    /**
     * 根据estateid查找街道关联信息
     */
    public List<EstateStreetPo> getEstateStreetByEstateId(GetEstateStreetByEstateIdRequest request) {
        return new ArrayList<>();
    }

    /**
     * 添加/修改/删除小区街道关联信息
     */
    @Transactional
    public Integer addOrUpdateEstateStreet(AddOrUpdateEstateStreetRequest request) {
        return 0;
    }
}