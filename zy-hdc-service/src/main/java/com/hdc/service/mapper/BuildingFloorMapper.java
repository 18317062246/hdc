package com.hdc.service.mapper;

import com.hdc.entity.po.building.BuildingFloorPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 栋座
 * */
@Repository
public interface BuildingFloorMapper {
    Integer insert(BuildingFloorPo t);

    Integer updateById(BuildingFloorPo t);

    Integer deleteByID(@Param("id") List<Integer> floorIds, @Param("userNo") String userNo, @Param("userName") String userName);

    List<BuildingFloorPo> getByBuildingId(@Param("buildingId") Long integer);
}
