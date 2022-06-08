package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.constants.HDCEnumConstants;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.po.criteria.EnumItemCriteria;
import com.hdc.entity.po.criteria.EnumItemRelationCriteria;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.EnumItemRelationPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.EnumItemMapper;
import io.swagger.models.auth.In;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Slf4j
@Component
@DS("hdc")
public class EnumItemDao implements IBaseDao<EnumItemPo, Integer> {
    @Resource
    private EnumItemMapper enumItemMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 获取所有枚举类
     */

    /**
     * 获取所有枚举类
     */
    @Cacheable(value = "getAllOptionEnumItemCache")
    public HashMap<String, Integer> getAllOptionEnumItemCache() {
        EnumItemCriteria search = new EnumItemCriteria();
        HashMap<String, Integer> result = new HashMap<String, Integer>();
        search.setIsShow(false);
        List<EnumItemPo> resultList = enumItemMapper.searchByCriteria(search);
        if (resultList != null && !CollectionUtils.isEmpty(resultList)) {
            for (EnumItemPo item : resultList) {
                if (item.getEnumName().equals(HDCEnumConstants.FUNCTION_MODULE) ||
                        item.getEnumName().equals(HDCEnumConstants.OPERTION_ITEM) ||
                        item.getEnumName().equals(HDCEnumConstants.OPERTION_TYPE)) {

                    result.put(item.getEnumName() + item.getItemNo(), item.getItemID());
                }
            }
        }
        return result;
    }

    @Override
    public EnumItemPo insert(EnumItemPo t) {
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
    public Integer updateById(EnumItemPo t) {
        t.setUpdateTime(new Date());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        return enumItemMapper.updateById(t);
    }

    @Override
    public EnumItemPo getById(Integer id) {
        return enumItemMapper.getById(id);
    }

    /**
     * 批量插入
     */
    public Boolean batchInsert(List<EnumItemPo> enumItemList) {
        if (CollectionUtils.isEmpty(enumItemList)) {
            return false;
        }
        for (EnumItemPo item : enumItemList) {
            item.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
            item.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
            item.setUpdateTime(new Date());
            enumItemMapper.insert(item);
        }
        return true;
    }

    /**
     * 搜索枚举项
     */
    public List<EnumItemPo> searchByCriteria(EnumItemCriteria search) {
        List<EnumItemPo> resultList = enumItemMapper.searchByCriteria(search);
        return resultList;
    }

    /**
     * 批量更新和删除
     */
    public Boolean batchDeleteAndUpdate(List<EnumItemPo> updateEnumItemList, List<Integer> deleteIds) {

        try {
            if (!CollectionUtils.isEmpty(deleteIds)) {
                enumItemMapper.batchDelete(deleteIds);
            }
            if (!CollectionUtils.isEmpty(updateEnumItemList)) {
                for (EnumItemPo item : updateEnumItemList) {
                    item.setUpdateTime(new Date());
                    item.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
                    item.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
                    enumItemMapper.updateById(item);
                }
            }
        } catch (Exception ex) {
            log.error("batchDeleteAndUpdate" + ex);
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        return true;
    }

    /**
     * 批量检查重复
     */
    public List<String> batchGetByNameAndEnum(Integer enumId, List<String> itemNameList){
        return  enumItemMapper.batchGetByNameAndEnum(enumId,itemNameList);
    }

    /**
     * 根据枚举id、枚举项名查找枚举项总数
     */
    public int getByEumItemAndEnum( int enumId, int enumItemId, String enumItemName)
    {
        return  enumItemMapper.getByEumItemAndEnum(enumId,enumItemId,enumItemName);
    }
    /**
     * 枚举项关联关系
     */
    public List<EnumItemRelationPo> searchEnumItemRelationByCriteria(EnumItemRelationCriteria criteria)
    {
        return  enumItemMapper.searchEnumItemRelationByCriteria(criteria);
    }

    /**
     * 枚举项关联关系修改
     */
    public int updateEnumItemRelationList(Integer id, List<Integer> relationIdList)
    {
        return enumItemMapper.updateEnumItemRelationList(id,relationIdList);
    }
}