package com.hdc.service.service.estate;

import com.hdc.entity.dto.request.uplinkInfo.AddOrUpdateBuildingUplinkInfoRequest;
import com.hdc.entity.dto.request.uplinkInfo.GetBuildingUplinkInfoByBuildingIdRequest;
import com.hdc.entity.po.building.BuildingUplinkInfoPo;
import org.springframework.stereotype.Service;

/**
 *  附加工商写字楼信息
 * */
@Service
public class UplinkInfoService {
    /**
     *  添加/修改 栋座表附加工商写字楼信息
     * */
    public Long addOrUpdateBuildingUplinkInfo(AddOrUpdateBuildingUplinkInfoRequest request)
    {
        return 0L;
    }
    /**
     *  获取 栋座盘表附加工商写字楼信息
     * */
    public BuildingUplinkInfoPo getBuildingUplinkInfoByBuildingId(GetBuildingUplinkInfoByBuildingIdRequest request)
    {
        return null;
    }
}