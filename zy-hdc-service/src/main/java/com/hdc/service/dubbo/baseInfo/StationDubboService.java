package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IStationDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.station.*;
import com.hdc.entity.po.baseInfo.StationPo;
import com.hdc.service.service.baseInfo.StationService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IStationDubboService.class)
public class StationDubboService implements IStationDubboService {
    @Autowired
    private StationService stationService;

    @Autowired
    private APermissionService aPermissionService;

    /**
     * 根据地铁站ID查找地铁站
     */
    @Override
    public DataResult<StationPo> getStationById(GetStationByIdRequest request) {
        return DataResult.Success(stationService.getStationById(request));
    }

    /**
     * 添加地铁站
     */
    @Override
    public DataResult<Integer> addStation(AddStationRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.subway-station.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(stationService.addStation(request));
    }


    /**
     * 根据ID更新地铁站信息
     */
    @Override
    public DataResult<Integer> updateStation(UpdateStationRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.subway-station.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(stationService.updateStation(request));
    }


    /**
     * 地铁站搜索
     */
    @Override
    public DataResult<PageInfo<StationPo>> searchStation(SearchStationRequest request) {
        return DataResult.Success(stationService.searchStation(request));
    }


    /**
     * 根据地铁站ID列表批量删除地铁站
     */
    @Override
    public DataResult<Integer> batchDeleteStation(BatchDeleteStationRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.subway-station.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(stationService.batchDeleteStation(request));
    }


    /**
     * 检查地铁站名字是否存在
     */
    @Override
    public DataResult<Boolean> checkStationName(CheckStationNameRequest request) {
        return DataResult.Success(stationService.checkStationName(request));
    }
}
