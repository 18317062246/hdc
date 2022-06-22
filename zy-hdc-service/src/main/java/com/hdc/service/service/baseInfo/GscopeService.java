package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.gscope.*;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import com.hdc.entity.po.baseInfo.GscopePo;
import com.hdc.entity.po.criteria.GscopeCriteria;
import com.hdc.entity.po.criteria.StationCriteria;
import com.hdc.service.dao.baseInfo.GscopeDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 板块Service
 * */
@Service
public class GscopeService {
    @Autowired
    GscopeDao gscopeDao;
    @Autowired
    OperationLogService operationLogService;
    /**
     * 增加板块
     */
    @Transactional
    public Integer addGscope(AddGscopeRequest request) {
        CheckGscopeNameRequest checkGscopeNameRequest = new CheckGscopeNameRequest();
        checkGscopeNameRequest.setDistrictId(request.getModel().getDistrictID());
        checkGscopeNameRequest.setGscopeName(request.getModel().getGscopeName());
        Boolean checkName = gscopeDao.getByDistrictAndGscope(checkGscopeNameRequest);
        if (!checkName) {
            throw new RuntimeException(ResultCode.GscopeExists.getCode().toString());
        }

        GscopePo result = gscopeDao.insert(request.getModel());

        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Gscope, OpertionTypeEnum.Add, String.format("新增板块%s。", request.getModel().getGscopeName()));

        return result.getGscopeID();
    }

    /**
     * 根据ID删除板块信息
     */
    @Transactional
    public Integer deleteGscopeById(DeleteGscopeByIdRequest request) {
        GscopePo gscopePo = gscopeDao.getById(request.getGscopeId());
        if (gscopePo == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }

        List<String> checkDeleteList = gscopeDao.checkDelete(gscopePo.getGscopeID());

        if (checkDeleteList != null && checkDeleteList.size() > 0) {
            String msg = StringUtils.join(checkDeleteList, "、");
            Throwable throwable = new Throwable(ResultCode.GscopeNotDelete.getMessage().replace("{0}",msg));
            throw new RuntimeException(ResultCode.GscopeNotDelete.getCode().toString(),throwable);
        }
        Integer result = gscopeDao.markForDelete(request.getGscopeId());
        operationLogService.insert(FunctionModuleEnum.RecycleBin.DictionaryParam, OperationItemEnum.Gscope, OpertionTypeEnum.Delete, String.format("删除版块%s。", gscopePo.getGscopeName()));

        return result;
    }

    /**
     * 根据板块ID查找板块信息
     */
    public GscopePo getGscopeById(GetGscopeByIdRequest request) {
        GscopePo gscopePo = gscopeDao.getById(request.getGscopeId());
        if (gscopePo == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }
        return gscopePo;
    }

    /**
     * 搜索板块
     */
    public PageInfo<GscopePo> searchGscope(SearchGscopeRequest request) {
        GscopeCriteria gscopeCriteria = new GscopeCriteria();
        BeanUtils.copyProperties(request,gscopeCriteria);
        return gscopeDao.searchGscope(gscopeCriteria);
    }

    public List<GscopePo> getGScopeByDistrictId(GetGscopeByDistrictIdRequest request) {
        GscopeCriteria gscopeCriteria = new GscopeCriteria();
        BeanUtils.copyProperties(request,gscopeCriteria);
        return gscopeDao.getGScopeByDistrictId(gscopeCriteria);
    }



    /**
     * 根据城市ID和板块ID更新板块信息
     */
    @Transactional
    public Integer updateGscope(UpdateGscopeRequest request) {
        GscopePo gscopeInDb = gscopeDao.getById(request.getModel().getGscopeID());
        if (gscopeInDb == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }
        if (request.getModel().getUpdateTime() != null && gscopeInDb.getUpdateTime() != null && gscopeInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.GscopeOutofDate.getCode().toString());
        }

        CheckGscopeNameRequest checkGscopeNameRequest = new CheckGscopeNameRequest();
        checkGscopeNameRequest.setDistrictId(request.getModel().getDistrictID());
        checkGscopeNameRequest.setGscopeName(request.getModel().getDistrictName());
        Boolean checkName = gscopeDao.getByDistrictAndGscope(checkGscopeNameRequest);
        if (!checkName) {
            throw new RuntimeException(ResultCode.GscopeExists.getCode().toString());
        }
        Integer integer = gscopeDao.updateById(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Gscope, OpertionTypeEnum.Change, String.format("板块名字由:%s 变更为:%s", request.getModel().getGscopeName(), gscopeInDb.getGscopeName()));
        return integer;
    }

    /**
     * 检查板块名字是否存在
     */
    public Boolean checkGscopeName(CheckGscopeNameRequest request) {
        return gscopeDao.getByDistrictAndGscope(request);
    }
}
