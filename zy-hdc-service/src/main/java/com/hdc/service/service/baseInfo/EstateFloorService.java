package com.hdc.service.service.baseInfo;

import com.hdc.entity.dto.request.estateFloor.AddOrUpdateEstateFloorRequest;
import com.hdc.entity.dto.request.estateFloor.GetEstateFloorByBuildingIdRequest;
import com.hdc.entity.po.estate.EstateFloorPo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 小区街道Service
 * */
@Service
public class EstateFloorService {
    /**
     * 根据BuildingID查找楼层关联信息
     */
    public List<EstateFloorPo> getEstateFloorByBuildingId(GetEstateFloorByBuildingIdRequest request) {
        return new ArrayList<>();
    }

    /**
     * 添加/修改/删除楼层关联信息
     */
    public Integer addOrUpdateEstateFloor(AddOrUpdateEstateFloorRequest request) {
        return 0;
    }
}
