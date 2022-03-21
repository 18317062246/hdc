package com.hdc.service.mapper;



import com.hdc.entity.dto.request.station.CheckStationNameRequest;
import com.hdc.entity.po.baseInfo.StationPo;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.criteria.StationCriteria;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.entity.po.estate.EstateStorePo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoreMapper {
    Integer insert(StorePo t);
    Integer updateById(StorePo t);
    StorePo getById(@Param("id") Integer integer);
    List<StorePo> searchStore(StoreCriteria request);
    Integer checkStoreName(@Param("id") Integer id,@Param("name") String name,@Param("cityID") Integer cityID);
    Integer deleteStore(@Param("id")Integer storeId);
    List<EstateStorePo> getStoreEstateRelation(@Param("id")Integer id);
}
