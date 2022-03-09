package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.request.station.BatchDeleteStationRequest;
import com.hdc.entity.dto.request.station.CheckStationNameRequest;
import com.hdc.entity.dto.request.store.CheckStoreNameRequest;
import com.hdc.entity.dto.request.store.DeleteStoreRequest;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.criteria.StationCriteria;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.StoreMapper;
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
public class StoreDao implements IBaseDao<StorePo, Integer> {
    @Resource
    private StoreMapper storeMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public StorePo insert(StorePo t) {
        t.setCreateTime(new Date());
        t.setCreateTime(new Date());
        Integer insert = storeMapper.insert(t);
        t.setStoreID(insert);
        return insert > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(StorePo t) {
        t.setUpdateTime(new Date());
        return storeMapper.updateById(t);
    }

    @Override
    public StorePo getById(Integer integer) {
        StorePo byId = storeMapper.getById(integer);
        byId.setHouseList(storeMapper.getStoreEstateRelation(integer));
        return byId;
    }

    public PageInfo<StorePo> searchStation(StoreCriteria request) {
        request.setCityId(authUserUtils.getCurrentCityId());
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<StorePo> resultList = storeMapper.searchStore(request);
        PageInfo<StorePo> pageResult = new PageInfo<StorePo>(resultList);
        return pageResult;
    }

    public Integer deleteStore(DeleteStoreRequest request){
        return storeMapper.deleteStore(request.getStoreId());
    }

    public Boolean checkStoreName(CheckStoreNameRequest request){
        Integer integer = storeMapper.checkStoreName(request.getStoreId(),request.getStoreName(),request.getCityID());
        if(integer > 0){
            return false;
        }else{
            return true;
        }
    }
}
