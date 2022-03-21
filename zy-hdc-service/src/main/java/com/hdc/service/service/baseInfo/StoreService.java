package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.station.CheckStationNameRequest;
import com.hdc.entity.dto.request.store.*;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.baseInfo.StationPo;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.entity.po.estate.EstateStorePo;
import com.hdc.service.dao.baseInfo.StoreDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * 门店服务
 * */
@Service
public class StoreService {
    @Autowired
    StoreDao storeDao;
    @Autowired
    OperationLogService operationLogService;
    @Resource
    private AuthUserUtils authUserUtils;
    /**
     * 门店搜索
     */
    public PageInfo<StorePo> searchStore(SearchStoreRequest request) {
        StoreCriteria storeCriteria = new StoreCriteria();
        BeanUtils.copyProperties(request,storeCriteria);
        return storeDao.searchStation(storeCriteria);
    }

    /**
     * 检查门店名是否重复
     */
    public boolean checkStoreName(CheckStoreNameRequest request) {
        return storeDao.checkStoreName(request);
    }

    /**
     * 根据门店id删除门店信息
     */
    public Integer deleteStore(DeleteStoreRequest request) {
        Integer integer = storeDao.deleteStore(request);
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Store, OpertionTypeEnum.Delete, "添加门店ID:"+request.getStoreId());

        return integer;
    }

    /**
     * 添加门店信息
     */
    public Integer addStore(AddStoreRequest request) {
        CheckStoreNameRequest checkStoreNameRequest = new CheckStoreNameRequest();
        checkStoreNameRequest.setStoreId(request.getModel().getStoreID());
        checkStoreNameRequest.setStoreName(request.getModel().getStoreName());
        checkStoreNameRequest.setCityID(authUserUtils.getCurrentCityId());
        Boolean checkName = storeDao.checkStoreName(checkStoreNameRequest);
        request.getModel().setCityID(authUserUtils.getCurrentCityId());
        if (!checkName)
        {
            throw new RuntimeException(ResultCode.StoreExists.getCode().toString());
        }
        StorePo insert = storeDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Store, OpertionTypeEnum.Add, String.format("添加门店ID:%s", insert.getStoreID()));
        return insert.getStoreID();
    }

    /**
     * 修改门店信息
     */
    public Integer updateStore(UpdateStoreRequest request) {
        CheckStoreNameRequest checkStoreNameRequest = new CheckStoreNameRequest();
        checkStoreNameRequest.setStoreId(request.getModel().getStoreID());
        checkStoreNameRequest.setStoreName(request.getModel().getStoreName());
        Boolean checkName = storeDao.checkStoreName(checkStoreNameRequest);
        checkStoreNameRequest.setCityID(authUserUtils.getCurrentCityId());
        request.getModel().setCityID(authUserUtils.getCurrentCityId());
        if (!checkName)
        {
            throw new RuntimeException(ResultCode.StoreNotFound.getCode().toString());
        }

        StorePo storeInDb = storeDao.getById(request.getModel().getStoreID());
        if (storeInDb == null)
        {
            throw new RuntimeException(ResultCode.StoreExists.getCode().toString());
        }
        if (storeInDb.getUpdateTime().getTime() > request.getModel().getUpdateTime().getTime())
        {
            throw new RuntimeException(ResultCode.StoreOutofDate.getCode().toString());
        }
        List<EstateStorePo> houseList = request.getModel().getHouseList();
        request.getModel().setHouseList(
                 houseList.stream().
                         collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                 new TreeSet<>(Comparator.comparing(EstateStorePo::getEstateID))),
                                 ArrayList<EstateStorePo>::new))
        );
        Integer integer = storeDao.updateById(request.getModel());
        if (!request.getModel().getStoreName().equals(storeInDb.getStoreName()))
        {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Store, OpertionTypeEnum.Change,String.format("门店名:%s变更为%s",storeInDb.getStoreName(),request.getModel().getStoreName()));
        }
        return integer;
    }

    /**
     * 根据id查找门店信息
     */
    public StorePo getStoreById(GetStoreByIdRequest request) {
        if (request.getStoreId() <= 0)
        {
            throw new RuntimeException(ResultCode.StoreNotFound.getCode().toString());
        }
        return storeDao.getById(request.getStoreId());
    }
}
