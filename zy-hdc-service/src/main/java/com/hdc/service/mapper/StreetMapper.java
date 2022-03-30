package com.hdc.service.mapper;



import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.baseInfo.StreetPo;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.entity.po.criteria.StreetCriteria;
import com.hdc.entity.po.estate.EstateStorePo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StreetMapper {
    Integer insert(StreetPo t);
    Integer updateById(StreetPo t);
    StreetPo getById(@Param("id") Integer integer);
    List<StreetPo> searchStreet(StreetCriteria request);
    Integer checkStreetName(@Param("id") Integer id, @Param("name") String name, @Param("cityID") Integer cityID);
    Integer deleteStreetById(@Param("id") Integer streetId);
}
