package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.baseInfo.GscopePo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.GscopeMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@DS("hdc")
public class GscopeDao implements IBaseDao<GscopePo, Integer> {
    @Resource
    private GscopeMapper gscopeMapper;
    @Override
    public GscopePo insert(GscopePo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(GscopePo t)  {
        return null;
    }

    @Override
    public GscopePo getById(Integer integer) {
        return gscopeMapper.getById(integer);
    }
}
