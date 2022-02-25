package com.hdc.service.dao.BaseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.po.Criteria.EnumItemCriteria;
import com.hdc.entity.po.EnumItem.EnumItem;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.EnumItemMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Slf4j
@Component
@DS("hdc")
public class EnumItemDao implements IBaseDao<EnumItem, Integer> {
    @Resource
    private EnumItemMapper enumItemMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public EnumItem insert(EnumItem t) {
        t.setUpdateTime(new Date());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setCreateTime(new Date());
        Integer result = enumItemMapper.insert(t);
        return result > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer id) {
        return enumItemMapper.markForDelete(id);
    }

    @Override
    public Integer updateById(EnumItem t) {
        t.setUpdateTime(new Date());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        return enumItemMapper.updateById(t);
    }

    @Override
    public EnumItem getById(Integer id) {
        return enumItemMapper.getById(id);
    }

    /**
     * 批量插入
     */
    public Integer batchInsert(List<EnumItem> enumItemList) {
        if (CollectionUtils.isEmpty(enumItemList)) {
            return 0;
        }
        for (EnumItem item : enumItemList) {
            enumItemMapper.insert(item);
        }
        return 0;
    }

    /**
     * 搜索枚举项
     */
    public PageInfo<EnumItem> searchByCriteria(EnumItemCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<EnumItem> resultList = enumItemMapper.searchByCriteria(search);
        PageInfo<EnumItem> pageResult = new PageInfo<EnumItem>(resultList);
        return pageResult;
    }


    /**
     * 批量更新和删除
     */
    public Integer batchDeleteAndUpdate(List<EnumItem> updateEnumItemList, List<Integer> deleteIds) {
        if (CollectionUtils.isEmpty(deleteIds) || CollectionUtils.isEmpty(updateEnumItemList)) {
            return 0;
        }
        try {
            enumItemMapper.batchDelete(deleteIds);
            for (EnumItem item : updateEnumItemList) {
                item.setUpdateTime(new Date());
                item.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
                item.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
                enumItemMapper.updateById(item);
            }
        } catch (Exception ex) {
            log.error("batchDeleteAndUpdate" + ex);
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        return 1;
    }
}