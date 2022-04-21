package com.hdc.service.dao.clean;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.po.clean.CleanDataDifferentPo;
import com.hdc.entity.po.clean.CleanPo;
import com.hdc.entity.po.criteria.CleanCriteria;
import com.hdc.entity.po.criteria.CleanDataDifferentResultCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.CleanMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/4/21 11:25
 */
@Component
@DS("hdc")
public class CleanDao  implements IBaseDao<CleanPo, Long> {
    @Autowired
    CleanMapper cleanMapper;

    @Override
    public CleanPo insert(CleanPo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Long aLong) {
        return null;
    }

    @Override
    public Integer updateById(CleanPo t) {
        return null;
    }

    @Override
    public CleanPo getById(Long aLong) {
        return null;
    }

    public PageInfo<CleanPo> searchClean(CleanCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<CleanPo> resultList = cleanMapper.searchClean(request.getEstateNameMatch());
        PageInfo<CleanPo> pageResult = new PageInfo<CleanPo>(resultList);
        return pageResult;
    }

    public CleanPo getCleanEstateByEstateID(Integer estateId) {
        return cleanMapper.getCleanEstateByEstateID(estateId);
    }

    public List<CleanDataDifferentPo> cleanDataDifferent(CleanDataDifferentResultCriteria request) {
        if(request.getPageSize() != null && request.getPageIndex() != null){
            request.setPageIndex(request.getPageIndex() - 1 * request.getPageSize());
        }
        return cleanMapper.cleanDataDifferent(request.getEstateCode(), request.getContrastType(), request.getDifferentType(),request.getPageIndex(),request.getPageSize());
    }
}
