package com.hdc.service.mapper;

import com.hdc.entity.po.baseInfo.DistrictPo;
import org.springframework.stereotype.Repository;

/*
 * 行政区
 * */
@Repository
public interface DistrictMapper {
    DistrictPo getById(Integer id);
}