package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.entity.po.baseInfo.OfficeDistrictPo;
import com.hdc.entity.po.criteria.OfficeDistrictCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.OfficeDistrictMapper;
import com.hdc.service.utils.AuthUserUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class OfficeDistrictDao implements IBaseDao<OfficeDistrictPo, Integer> {
    @Resource
    private OfficeDistrictMapper officeDistrictMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public OfficeDistrictPo insert(OfficeDistrictPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        Integer id = officeDistrictMapper.insert(t);
        t.setOfficeDistrictID(id);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return officeDistrictMapper.markForDelete(integer, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(OfficeDistrictPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        return officeDistrictMapper.updateById(t);
    }

    @Override
    public OfficeDistrictPo getById(Integer integer) {
        return officeDistrictMapper.getById(integer);
    }

    /**
     * 搜索片区
     */
    public List<OfficeDistrictPo> searchByCriteria(OfficeDistrictCriteria search) {
        return officeDistrictMapper.searchByCriteria(search);
    }
    /**
     * 搜索片区
     */
    public PageInfo<OfficeDistrictPo> searchByCriteriaForPage(OfficeDistrictCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<OfficeDistrictPo> resultList = officeDistrictMapper.searchByCriteria(search);
        PageInfo<OfficeDistrictPo> pageResult = new PageInfo<OfficeDistrictPo>(resultList);
        return pageResult;
    }



    /**
     * 检查能否删除
     */
    public Integer checkDelete(Integer id) {
        return officeDistrictMapper.checkDelete(id);
    }

    /**
     * 检查能否添加
     */
    public Integer checkName(String name, Integer id) {
        return officeDistrictMapper.checkName(name, id);
    }
}
