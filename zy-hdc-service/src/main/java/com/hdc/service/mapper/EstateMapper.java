package com.hdc.service.mapper;

import com.hdc.entity.po.estate.EstatePo;
import org.springframework.stereotype.Repository;

/**
 * 小区
 * */
@Repository
public interface EstateMapper {
    EstatePo getById(Integer estateId);
}
