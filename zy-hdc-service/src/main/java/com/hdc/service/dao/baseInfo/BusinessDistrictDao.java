package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.po.criteria.BusinessDistrictCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BusinessDistrictMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class BusinessDistrictDao implements IBaseDao<BusinessDistrictPo, Integer> {
    @Resource
    private BusinessDistrictMapper businessDistrictMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public BusinessDistrictPo insert(BusinessDistrictPo t) {

        t.setCityID(authUserUtils.getCurrentCityId());
        t.setCreateTime(new Date());
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateTime(new Date());
        Integer id = businessDistrictMapper.insert(t);
        t.setBusinessDistrictID(id);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return businessDistrictMapper.markForDelete(integer, authUserUtils.getCurrentUserInfo().getUserNo(), authUserUtils.getCurrentUserInfo().getUserName());
    }

    @Override
    public Integer updateById(BusinessDistrictPo t) {
        t.setCityID(authUserUtils.getCurrentCityId());
        t.setCreateTime(new Date());
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateTime(new Date());
        return businessDistrictMapper.updateById(t);
    }

    @Override
    public BusinessDistrictPo getById(Integer integer) {

        return businessDistrictMapper.getById(integer);
    }

    /**
     * 搜索片区
     */
    public List<BusinessDistrictPo> searchByCriteria(BusinessDistrictCriteria search) {
        search.setCityId(authUserUtils.getCurrentCityId());
        return businessDistrictMapper.searchByCriteria(search);
    }
    /**
     * 搜索片区
     */
    public PageInfo<BusinessDistrictPo> searchByCriteriaForPage(BusinessDistrictCriteria search) {
        search.setCityId(authUserUtils.getCurrentCityId());
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<BusinessDistrictPo> resultList = businessDistrictMapper.searchByCriteria(search);
        PageInfo<BusinessDistrictPo> pageResult = new PageInfo<BusinessDistrictPo>(resultList);
        return pageResult;
    }



    /**
     * 检查能否删除
     */
    public Integer checkDelete(Integer id) {
        return businessDistrictMapper.checkDelete(id);
    }

    /**
     * 检查能否添加
     */
    public Integer checkName(String name, Integer id) {
        return businessDistrictMapper.checkName(name, id);
    }
}
