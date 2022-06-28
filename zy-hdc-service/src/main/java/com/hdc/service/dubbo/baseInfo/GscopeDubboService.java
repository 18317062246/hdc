package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IGscopeDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.gscope.*;
import com.hdc.entity.po.baseInfo.GscopePo;
import com.hdc.service.service.baseInfo.GscopeService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IGscopeDubboService.class)
public class GscopeDubboService implements IGscopeDubboService {
    @Autowired
    private GscopeService gscopeService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 增加板块
     */
    @Override
    public DataResult<Integer> addGscope(AddGscopeRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.geographical-plate.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(gscopeService.addGscope(request));
    }

    /**
     * 根据ID删除板块信息
     */
    @Override
    public DataResult<Integer> deleteGscopeById(DeleteGscopeByIdRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.geographical-plate.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(gscopeService.deleteGscopeById(request));
    }

    /**
     * 根据板块ID查找板块信息
     */
    @Override
    public DataResult<GscopePo> getGscopeById(GetGscopeByIdRequest request) {
        return DataResult.Success(gscopeService.getGscopeById(request));
    }

    /**
     * 搜索板块
     */
    @Override
    public DataResult<PageInfo<GscopePo>> searchGscope(SearchGscopeRequest request) {
        return DataResult.Success(gscopeService.searchGscope(request));
    }


    /**
     * 根据城市ID和板块ID更新板块信息
     */
    @Override
    public DataResult<Integer> updateGscope(UpdateGscopeRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.geographical-plate.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(gscopeService.updateGscope(request));
    }

    /**
     * 检查板块名字是否存在
     */
    @Override
    public DataResult<Boolean> checkGscopeName(CheckGscopeNameRequest request) {
        return DataResult.Success(gscopeService.checkGscopeName(request));
    }

    /**
     * 通过行政区ID查询版块信息
     */
    @Override
    public DataResult<List<GscopePo>> getGScopeByDistrictId(GetGscopeByDistrictIdRequest request) {
        return DataResult.Success(gscopeService.getGScopeByDistrictId(request));
    }
}