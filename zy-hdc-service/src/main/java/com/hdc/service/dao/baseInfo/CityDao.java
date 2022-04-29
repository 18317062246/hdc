package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.baseInfo.CityPo;
import com.hdc.entity.po.criteria.EnumCriteria;
import com.hdc.entity.po.enumItem.EnumPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.CityMapper;
import com.hdc.service.mapper.EnumMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@Component
@DS("hdc")
public class CityDao {
    @Resource
    private CityMapper cityMapper;

    /**
     * 获取所有
     */
    public List<CityPo> getAll() {
        return cityMapper.getAll();
    }
}