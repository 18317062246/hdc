package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.criteria.EnumCriteria;
import com.hdc.entity.po.enumItem.EnumPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.EnumMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@Component
@DS("hdc")
public class EnumDao implements IBaseDao<EnumPo, Integer> {
    @Resource
    private EnumMapper enumMapper;

    /**
     * 搜索枚举
     */
    public List<EnumPo> searchByCriteria(EnumCriteria search) {
        List<EnumPo> resultList = enumMapper.searchByCriteria(search);
        return resultList;
    }

    @Override
    public EnumPo insert(EnumPo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(EnumPo t) {
        return null;
    }

    @Override
    public EnumPo getById(Integer integer) {
        return null;
    }
}