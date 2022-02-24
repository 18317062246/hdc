package com.hdc.service.dao;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.po.BusinessZone.BusinessZone;
import com.hdc.entity.po.Criteria.BusinessZoneCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BusinessZoneMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class BusinessZoneDao implements IBaseDao<BusinessZone, Integer> {

    @Resource
    private BusinessZoneMapper businessZoneMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public BusinessZone insert(BusinessZone t) {
        t.setCityID(authUserUtils.getCurrentCityId());
        t.setCreateTime(new Date());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateTime(new Date());
        int id = businessZoneMapper.insert(t);
        t.zoneID = id;
        return t;
    }

    @Override
    public int markForDelete(Integer id) {
        return businessZoneMapper.markForDelete(id, authUserUtils.getCurrentUserInfo().getUserNo(), authUserUtils.getCurrentUserInfo().getUserName());
    }

    @Override
    public int updateById( BusinessZone t) {
        t.setCityID(authUserUtils.getCurrentCityId());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateTime(new Date());
        return businessZoneMapper.updateById(t);
    }

    @Override
    public BusinessZone getById(Integer id) {
        return businessZoneMapper.getById(id);
    }

    /**
     * 根据城市id和名字查找片区总数
     */
    public int getByCityAndBusinessZone(int businessZoneId, String businessZoneName) {
        return businessZoneMapper.getByCityAndBusinessZone(authUserUtils.getCurrentCityId(), businessZoneId, businessZoneName);
    }

    /**
     * 搜索片区
     */
    public List<BusinessZone> searchByCriteria(BusinessZoneCriteria search) {
        search.setCityId(authUserUtils.getCurrentCityId());
        List<BusinessZone> resultList = businessZoneMapper.searchByCriteria(search);

        return resultList;
    }

    /**
     * 判断是否允许删除
     */
    public List<String> checkDelete(int zoneId) {
        return businessZoneMapper.checkDelete(zoneId);
    }

    /**
     * 根据id删除 记录用户no和用户名
     */
    public int markForDelete(int id) {
        return businessZoneMapper.markForDelete(id, authUserUtils.getCurrentUserInfo().getUserNo(), authUserUtils.getCurrentUserInfo().getUserName());
    }
}

