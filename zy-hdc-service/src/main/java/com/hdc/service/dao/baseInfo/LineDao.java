package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.entity.po.baseInfo.LinePo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.AuthorizedUserMapper;
import com.hdc.service.mapper.LineMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@DS("hdc")
public class LineDao implements IBaseDao<LinePo, Integer> {

    @Resource
    private LineMapper lineMapper;


    @Override
    public LinePo insert(LinePo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Integer s) {
        return null;
    }

    @Override
    public Integer updateById(LinePo t) {
        return null;
    }

    @Override
    public LinePo getById(Integer s) {
        return lineMapper.getById(s);
    }
}
