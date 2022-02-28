package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.station.*;
import com.hdc.entity.po.baseInfo.StationPo;
import org.springframework.stereotype.Service;

/**
 * 地铁站服务
 * */
@Service
public class StationService {
    /**
     * 根据地铁站ID查找地铁站
     */
    public StationPo getStationById(GetStationByIdRequest request) {
        return null;
    }

    /**
     * 添加地铁站
     */
    public Integer addStation(AddStationRequest request) {
        return 0;
    }

    /**
     * 根据ID更新地铁站信息
     */
    public Integer updateStation(UpdateStationRequest request) {
        return 0;
    }

    /**
     * 地铁站搜索
     */
    public PageInfo<StationPo> searchStation(SearchStationRequest request) {
        return null;
    }

    /**
     * 根据地铁站ID列表批量删除地铁站
     */
    public Integer batchDeleteStation(BatchDeleteStationRequest request) {
        return 0;
    }

    /**
     * 检查地铁站名字是否存在
     */
    public Boolean checkStationName(CheckStationNameRequest request) {
        return false;
    }
}
