package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.station.*;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.baseInfo.StationPo;
import com.hdc.entity.po.criteria.StationCriteria;
import com.hdc.service.config.ServiceAppConfig;
import com.hdc.service.dao.baseInfo.StationDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 地铁站服务
 * */
@Service
public class StationService {
    @Autowired
    StationDao stationDao;
    @Autowired
    OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    /**
     * 根据地铁站ID查找地铁站
     */
    public StationPo getStationById(GetStationByIdRequest request) {
        if (request.getStationId() <= 0)
        {
            throw new RuntimeException(ResultCode.StationNotFound.getCode().toString());
        }
        return stationDao.getById(request.getStationId());
    }

    /**
     * 添加地铁站
     */
    @Transactional
    public Integer addStation(AddStationRequest request) {
        CheckStationNameRequest checkStationNameRequest = new CheckStationNameRequest();
        checkStationNameRequest.setLineId(request.getModel().getLineID());
        checkStationNameRequest.setStationId(request.getModel().getStationID());
        checkStationNameRequest.setStationName(request.getModel().getStationName());
        Boolean checkName = stationDao.checkStationNameRequest(checkStationNameRequest);
        if (!checkName){
            throw new RuntimeException(ResultCode.StationExists.getCode().toString());
        }
        StationPo insert = stationDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Station, OpertionTypeEnum.Add, String.format("添加地铁线ID:%s", insert.getStationID()));
        return insert.getStationID();

    }

    /**
     * 根据ID更新地铁站信息
     */
    @Transactional
    public Integer updateStation(UpdateStationRequest request) {
        CheckStationNameRequest checkStationNameRequest = new CheckStationNameRequest();
        checkStationNameRequest.setLineId(request.getModel().getLineID());
        checkStationNameRequest.setStationId(request.getModel().getStationID());
        checkStationNameRequest.setStationName(request.getModel().getStationName());
        Boolean checkName = stationDao.checkStationNameRequest(checkStationNameRequest);
        if (!checkName)
        {
            throw new RuntimeException(ResultCode.StationExists.getCode().toString());
        }

        StationPo stationInDb = stationDao.getById(request.getModel().getStationID());
        if (stationInDb == null)
        {
            throw new RuntimeException(ResultCode.StationExists.getCode().toString());
        }
        if (stationInDb.getUpdateTime().getTime() > request.getModel().getUpdateTime().getTime())
        {
            throw new RuntimeException(ResultCode.StationOutofDate.getCode().toString());
        }
        Integer integer = stationDao.updateById(request.getModel());
        if (!request.getModel().getStationName().equals(stationInDb.getStationName()))
        {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Station, OpertionTypeEnum.Change,String.format("地铁点%s变更为%s",stationInDb.getStationName(),request.getModel().getStationName()));
        }

        return integer;
    }

    /**
     * 地铁站搜索
     */
    public PageInfo<StationPo> searchStation(SearchStationRequest request) {
        StationCriteria stationCriteria = new StationCriteria();
        BeanUtils.copyProperties(request,stationCriteria);
        if(stationCriteria.getCityId()==null || stationCriteria.getCityId()==0) {
            stationCriteria.setCityId(serviceAppConfig.cityId);
        }
        return stationDao.searchStation(stationCriteria);
    }

    /**
     * 根据地铁站ID列表批量删除地铁站
     */
    @Transactional
    public Integer batchDeleteStation(BatchDeleteStationRequest request) {
        Integer integer = stationDao.batchDeleteStation(request);
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Station, OpertionTypeEnum.Delete,"地铁点:" + request.getStationIdList().toString());
        return integer;
    }

    /**
     * 检查地铁站名字是否存在
     */
    public Boolean checkStationName(CheckStationNameRequest request) {
        return stationDao.checkStationNameRequest(request);
    }
}
