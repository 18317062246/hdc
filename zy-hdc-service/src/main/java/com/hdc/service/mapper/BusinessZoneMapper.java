package com.hdc.service.mapper;

import com.hdc.entity.po.BaseInfo.BusinessZonePo;
import com.hdc.entity.po.Criteria.BusinessZoneCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
* 板块
* */
@Repository
public interface BusinessZoneMapper {
    /**
     * 根据城市id和名字查找片区总数
     */
    int getByCityAndBusinessZone(@Param("cityId") int cityId, @Param("zoneId") int businessZoneId, @Param("zoneName") String businessZoneName);

    /**
     * 搜索片区
     */
    List<BusinessZonePo>  searchByCriteria(BusinessZoneCriteria criteria);

    /**
     * 判断是否允许删除
     */
    List<String> checkDelete(@Param("zoneId") int zoneId);

    /**
     * 根据id删除 记录用户no和用户名
     */
    int markForDelete(@Param("id") int id, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 更新片区信息
     */
    int updateById(BusinessZonePo t);

    /**
     * 添加片区
     */
    int insert(BusinessZonePo t);

    /**
     * 查找单个片区
     */
    BusinessZonePo getById(int zoneId);
}
