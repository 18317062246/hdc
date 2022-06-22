package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.entity.po.criteria.BusinessZoneCriteria;
import com.hdc.entity.po.criteria.RecycleBinCriteria;
import com.hdc.service.dao.baseInfo.RecycleBinDao;
import com.hdc.service.mapper.RecycleBinMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 回收站服务接口
 * */
@Service
public class RecycleBinService {
    @Autowired
    RecycleBinDao recycleBinDao;
    @Autowired
    OperationLogService operationLogService;
    /**
     * 回收站搜索
     */
    public PageInfo<RecycleBinPo> searchRecycleBin(SearchRecycleBinRequest request) {
        RecycleBinCriteria criteria = new RecycleBinCriteria();
        BeanUtils.copyProperties(request, criteria);
        return recycleBinDao.searchByCriteria(criteria);
    }

    /**
     * 批量删除房源
     */
    @Transactional
    public Integer batchDeleteHouse(BatchDeleteHouseRequest request) {
        if (request.getHouseIdList().size() == 0) {
            throw new RuntimeException(ResultCode.RecycleBinIdListEmpty.getCode().toString());
        }
        Integer integer = recycleBinDao.batchDeleteHouse(request.getHouseIdList().stream().distinct().collect(Collectors.toList()));
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.DeleteEstate, OpertionTypeEnum.Delete, "删除ID:"+request.getHouseIdList());
        return integer;
    }

    /**
     * 批量恢复房源
     */
    @Transactional
    public Integer batchRestoreHouse(BatchRestoreHouseRequest request) {
        if (request.getHouseIdList().size() == 0) {
            throw new RuntimeException(ResultCode.RecycleBinIdListEmpty.getCode().toString());
        }
        Integer integer = recycleBinDao.batchRestoreHouse(request.getHouseIdList().stream().distinct().collect(Collectors.toList()));
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.RecoveryEstate, OpertionTypeEnum.Recovery, "恢复ID:"+request.getHouseIdList());
        return integer;
    }

    /**
     * 回收站搜索
     */
    public List<RecycleBinPo> searchRecycleBins(SearchRecycleBinRequest request) {
        RecycleBinCriteria criteria = new RecycleBinCriteria();
        BeanUtils.copyProperties(request, criteria);
        return recycleBinDao.searchByCriterias(criteria);
    }
}
