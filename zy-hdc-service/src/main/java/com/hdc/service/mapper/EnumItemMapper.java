package com.hdc.service.mapper;

import com.hdc.entity.po.Criteria.EnumItemCriteria;
import com.hdc.entity.po.Criteria.EnumItemRelationCriteria;
import com.hdc.entity.po.EnumItem.EnumItem;
import com.hdc.entity.po.EnumItem.EnumItemRelation;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 枚举
 * */
@Repository
public interface EnumItemMapper {


    /**
     * 批量删除
     */
    Integer batchDelete(@Param("list") List<Integer> deleteIds);

    /**
     * 搜索枚举项
     */
    List<EnumItem> searchByCriteria(EnumItemCriteria criteria);

    /**
     * 根据枚举id、枚举项名查找枚举项总数
     */
    Integer getByEumItemAndEnum(@Param("enumId") Integer enumId, @Param("enumItemId") Integer enumItemId, @Param("enumItemName") String enumItemName);

    /***
     * 批量检查重复
     * */
    List<String> batchGetByNameAndEnum(@Param("enumId") Integer enumId, @Param("itemNames") List<String> itemNames);

    /**
     * 枚举项关联搜索
     */
    List<EnumItemRelation> searchEnumItemRelationByCriteria(EnumItemRelationCriteria criteria);

    /**
     * 枚举项关联关系修改
     */
    Integer updateEnumItemRelationList(@Param("id") Integer id, @Param("reliationIdList") List<Integer> relationIdList);

    /**
     * 更新
     */
    Integer updateById(EnumItem item);

    /**
     * 更新
     */
    Integer insert(EnumItem item);

    /**
     * 删除
     */
    Integer markForDelete(Integer id);

    /**
     * 删除
     */
    EnumItem getById(Integer id);
}