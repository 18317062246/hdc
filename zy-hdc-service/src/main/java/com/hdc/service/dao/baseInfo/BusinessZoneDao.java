package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import com.hdc.entity.po.criteria.BusinessZoneCriteria;
import com.hdc.entity.po.operationLog.OperationLogPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BusinessZoneMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class BusinessZoneDao implements IBaseDao<BusinessZonePo, Integer> {

    @Resource
    private BusinessZoneMapper businessZoneMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public BusinessZonePo insert(BusinessZonePo t) {
        t.setCityID(authUserUtils.getCurrentCityId());
        t.setCreateTime(new Date());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateTime(new Date());
        Integer id = businessZoneMapper.insert(t);
        t.zoneID = id;
        return t;
    }

    @Override
    public Integer markForDelete(Integer id) {
        return businessZoneMapper.markForDelete(id, authUserUtils.getCurrentUserInfo().getUserNo(), authUserUtils.getCurrentUserInfo().getUserName());
    }

    @Override
    public Integer updateById(BusinessZonePo t) {
        t.setCityID(authUserUtils.getCurrentCityId());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateTime(new Date());
        return businessZoneMapper.updateById(t);
    }

    @Override
    public BusinessZonePo getById(Integer id) {
        return businessZoneMapper.getById(id);
    }

    /**
     * 根据城市id和名字查找片区总数
     */
    public Integer getByCityAndBusinessZone(Integer businessZoneId, String businessZoneName) {
        return businessZoneMapper.getByCityAndBusinessZone(authUserUtils.getCurrentCityId(), businessZoneId, businessZoneName);
    }

    /**
     * 搜索片区
     */
    public PageInfo<BusinessZonePo> searchByCriteria(BusinessZoneCriteria search) {
        search.setCityId(authUserUtils.getCurrentCityId());
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<BusinessZonePo> resultList = businessZoneMapper.searchByCriteria(search);
        PageInfo<BusinessZonePo> pageResult = new PageInfo<BusinessZonePo>(resultList);
        return pageResult;
    }

    /**
     * 判断是否允许删除
     */
    public List<String> checkDelete(Integer zoneId) {
        return businessZoneMapper.checkDelete(zoneId);
    }

}

