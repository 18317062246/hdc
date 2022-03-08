package com.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.EstateMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 楼盘
 */
@Component
@DS("hdc")
public class EstateDao implements IBaseDao<EstatePo, Integer> {
    @Resource
    private EstateMapper estateMapper;

    @Override
    public EstatePo insert(EstatePo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(EstatePo t) {
        return null;
    }

    @Override
    public EstatePo getById(Integer integer) {
        return estateMapper.getById(integer);
    }
}
