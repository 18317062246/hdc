package com.hdc.service.mapper;

import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.po.criteria.DistrictCriteria;
import com.hdc.entity.po.estate.EstateStorePo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * 行政区
 * */
@Repository
public interface DistrictMapper {
    DistrictPo getById(Integer id);
    Integer insert(DistrictPo t);
    Integer updateById(DistrictPo t);

    List<DistrictPo> searchDistrict(DistrictCriteria request);

    Integer deleteStation(@Param("id")Integer streetId,@Param("userNo") String userNo,@Param("userName")String userName);

    Integer checkDistrictNameRequest(@Param("id")Integer districtId, @Param("name")String districtName, @Param("cityID")Integer cityId);

    List<String> checkDelete(@Param("id")Integer districtId);
}