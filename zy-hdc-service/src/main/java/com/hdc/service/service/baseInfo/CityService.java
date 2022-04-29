package com.hdc.service.service.baseInfo;

import com.hdc.entity.po.baseInfo.CityPo;
import com.hdc.service.dao.baseInfo.CityDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 城市Service
 * */
@Service
public class CityService {
    @Autowired
    private CityDao cityDao;
    /**
     * 枚举项搜索
     */
    public List<CityPo> getAll() {
        return cityDao.getAll();
    }
}
