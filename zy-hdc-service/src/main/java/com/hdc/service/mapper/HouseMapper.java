package com.hdc.service.mapper;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 房间
 * */
@Repository
public interface HouseMapper {
     List<String> isContractProperty(@Param("houseIDs") List<Long> houseIDs, @Param("buildingIDs") List<Long> buildingIDs);

     /**
      * 根据栋座id 锁定下面所有房间
      */
     Integer lockHouseByBuildingId(Long buildingId);
}
