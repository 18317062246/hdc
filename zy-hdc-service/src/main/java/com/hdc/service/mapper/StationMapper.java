package com.hdc.service.mapper;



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
    Integer batchDeleteStation(@Param("list")List<Integer> list);
    Integer checkStationNameRequest(@Param("lineId") Integer lineId,@Param("stationId") Integer stationId,@Param("stationName") String stationName);
}
