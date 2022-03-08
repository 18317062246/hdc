package com.hdc.service.mapper;



import com.hdc.entity.dto.request.station.BatchDeleteStationRequest;
import com.hdc.entity.dto.request.station.CheckStationNameRequest;
import com.hdc.entity.po.baseInfo.StationPo;
import com.hdc.entity.po.criteria.StationCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StationMapper {
    Integer insert(StationPo t);
    Integer updateById(StationPo t);
    StationPo getById(@Param("id") Integer integer);
    List<StationPo> searchStation(StationCriteria request);
    Integer batchDeleteStation(BatchDeleteStationRequest request);
    Integer CheckStationNameRequest(CheckStationNameRequest request);
}
