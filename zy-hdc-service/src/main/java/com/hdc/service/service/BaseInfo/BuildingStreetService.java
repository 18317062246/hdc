package com.hdc.service.service.BaseInfo;


import com.hdc.entity.dto.request.BuildingStreet.AddOrUpdateBuildingStreetRequest;
import com.hdc.entity.dto.request.BuildingStreet.GetBuildingStreetByBuildingIdRequest;
import com.hdc.entity.po.BaseInfo.BuildingStreetPo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 栋座街道Service
 * */
@Service
public class BuildingStreetService {
    /**
     * 根据BuildingID查找街道关联信息
     */
    public List<BuildingStreetPo> getBuildingStreetByBuildingId(GetBuildingStreetByBuildingIdRequest request) {
        return new ArrayList<>();
    }

    /**
     * 添加/修改/删除栋座街道关联信息
     */
    public Integer addOrUpdateBuildingStreet(AddOrUpdateBuildingStreetRequest request) {
        return 1;
    }
}
