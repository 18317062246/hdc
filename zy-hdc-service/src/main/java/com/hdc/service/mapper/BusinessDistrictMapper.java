package com.hdc.service.mapper;

import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import org.springframework.stereotype.Repository;

/*
 * 业务行政区
 * */
@Repository
public interface BusinessDistrictMapper {
    BusinessDistrictPo getById(Integer id);
}