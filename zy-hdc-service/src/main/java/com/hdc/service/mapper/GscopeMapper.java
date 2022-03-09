package com.hdc.service.mapper;

import com.hdc.entity.po.baseInfo.GscopePo;
import org.springframework.stereotype.Repository;

/*
 * 板块
 * */
@Repository
public interface GscopeMapper {
    GscopePo getById(Integer id);
}
