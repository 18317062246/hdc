package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.DistrictMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@DS("hdc")
public class DistrictDao implements IBaseDao<DistrictPo, Integer> {
    @Resource
    private DistrictMapper districtMapper;
    @Override
    public DistrictPo insert(DistrictPo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(DistrictPo t) {
        return null;
    }

    @Override
    public DistrictPo getById(Integer integer) {
        return districtMapper.getById(integer);
    }
}