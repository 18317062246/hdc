package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BusinessDistrictMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@DS("hdc")
public class BusinessDistrictDao implements IBaseDao<BusinessDistrictPo, Integer> {
    @Resource
    private BusinessDistrictMapper businessDistrictMapper;
    @Override
    public BusinessDistrictPo insert(BusinessDistrictPo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(BusinessDistrictPo t) {
        return null;
    }

    @Override
    public BusinessDistrictPo getById(Integer integer) {
        return businessDistrictMapper.getById(integer);
    }
}
