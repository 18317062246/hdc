package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.request.station.BatchDeleteStationRequest;
import com.hdc.entity.dto.request.station.CheckStationNameRequest;
import com.hdc.entity.po.baseInfo.StationPo;
import com.hdc.entity.po.criteria.StationCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.StationMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/8 11:14
 */
@Component
@DS("hdc")
public class StationDao implements IBaseDao<StationPo, Integer> {
    @Resource
    private StationMapper stationMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public StationPo insert(StationPo t) {
        t.setCreateTime(new Date());
        Integer result = stationMapper.insert(t);
        return result > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(StationPo t) {
        return stationMapper.updateById(t);
    }

    @Override
    public StationPo getById(Integer integer) {
        return stationMapper.getById(integer);
    }

    public PageInfo<StationPo> searchStation(StationCriteria request) {
        request.setCityId(authUserUtils.getCurrentCityId());
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<StationPo> resultList = stationMapper.searchStation(request);
        PageInfo<StationPo> pageResult = new PageInfo<StationPo>(resultList);
        return pageResult;
    }

    public Integer batchDeleteStation(BatchDeleteStationRequest request){
        return stationMapper.batchDeleteStation(request.getStationIdList());
    }

    public Boolean checkStationNameRequest(CheckStationNameRequest request){
        Integer integer = stationMapper.checkStationNameRequest(request.getLineId(),request.getStationId(),request.getStationName());
        if(integer > 0){
            return false;
        }else{
            return true;
        }
    }
}
