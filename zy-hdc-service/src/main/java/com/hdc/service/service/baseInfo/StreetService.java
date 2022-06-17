package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.store.CheckStoreNameRequest;
import com.hdc.entity.dto.request.store.CheckStreetNameRequest;
import com.hdc.entity.dto.request.street.*;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.baseInfo.StreetPo;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.entity.po.criteria.StreetCriteria;
import com.hdc.entity.po.estate.EstateStorePo;
import com.hdc.service.config.ServiceAppConfig;
import com.hdc.service.dao.baseInfo.StreetDao;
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
 * 街道服务
 * */
@Service
public class StreetService {
    @Autowired
    StreetDao streetDao;
    @Autowired
    OperationLogService operationLogService;

    @Autowired
    private ServiceAppConfig serviceAppConfig;

    /**
     * 根据id查找街道信息
     */
    public StreetPo getStreetById(GetStreetByIdRequest request) {
        if (request.getStreetId() <= 0) {
            throw new RuntimeException(ResultCode.StreetNotFound.getCode().toString());
        }
        return streetDao.getById(request.getStreetId());
    }

    /**
     * 添加街道信息
     */
    public Integer addStreet(AddStreetRequest request) {
        CheckStreetNameRequest checkStreetNameRequest = new CheckStreetNameRequest();
        checkStreetNameRequest.setStreetId(request.getModel().getStreetID());
        checkStreetNameRequest.setStreetName(request.getModel().getStreetName());
        checkStreetNameRequest.setCityID(request.getModel().getCityID());
        Boolean checkName = streetDao.checkStreetName(checkStreetNameRequest);
        if (!checkName)
        {
            throw new RuntimeException(ResultCode.StreetNotFound.getCode().toString());
        }
        StreetPo insert = streetDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Street, OpertionTypeEnum.Add, String.format("添加街道ID:%s", insert.getStreetID()));
        return insert.getStreetID();
    }

    /**
     * 更新街道信息
     */
    public Integer updateStreet(UpdateStreetRequest request) {
        CheckStreetNameRequest checkStreetNameRequest = new CheckStreetNameRequest();
        checkStreetNameRequest.setStreetId(request.getModel().getStreetID());
        checkStreetNameRequest.setStreetName(request.getModel().getStreetName());
        checkStreetNameRequest.setCityID(request.getModel().getCityID());
        Boolean checkName = streetDao.checkStreetName(checkStreetNameRequest);
        if (!checkName)
        {
            throw new RuntimeException(ResultCode.StreetNotFound.getCode().toString());
        }

        StreetPo streetInDb = streetDao.getById(request.getModel().getStreetID());
        if (streetInDb == null)
        {
            throw new RuntimeException(ResultCode.StreetNotFound.getCode().toString());
        }
        if (streetInDb.getUpdateTime().getTime() > request.getModel().getUpdateTime().getTime())
        {
            throw new RuntimeException(ResultCode.StreetOutofDate.getCode().toString());
        }
        Integer integer = streetDao.updateById(request.getModel());
        if (!request.getModel().getStreetName().equals(streetInDb.getStreetName()))
        {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Store, OpertionTypeEnum.Change,String.format("街道名:%s变更为%s",streetInDb.getStreetName(),request.getModel().getStreetName()));
        }
        return integer;
    }

    /**
     * 根据街道id列表批量删除街道
     */
    public Integer deleteStreetById(DeleteStreetByIdRequest request) {
        Integer integer = streetDao.deleteStreetById(request);
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Street, OpertionTypeEnum.Delete, "删除街道ID:"+request.getStreetId());
        return integer;
    }

    /**
     * 搜索街道
     */
    public PageInfo<StreetPo> searchStreet(SearchStreetRequest request) {
        StreetCriteria streetCriteria = new StreetCriteria();
        BeanUtils.copyProperties(request,streetCriteria);
        if(streetCriteria.getCityID()==null || streetCriteria.getCityID()==0) {
            streetCriteria.setCityID(serviceAppConfig.cityId);
        }
        return streetDao.searchStreet(streetCriteria);
    }
}
