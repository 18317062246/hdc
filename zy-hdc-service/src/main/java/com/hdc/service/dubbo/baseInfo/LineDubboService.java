package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.ILineDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.line.*;
import com.hdc.entity.po.baseInfo.LinePo;
import com.hdc.service.service.baseInfo.LineService;
import com.hdc.service.service.dubbo.APermissionService;
import com.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = ILineDubboService.class)
public class LineDubboService implements ILineDubboService {

    @Autowired
    private LineService lineService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 根据地铁线ID查找地铁线
     **/
    @Override
    public DataResult<LinePo> getLineById(GetLineByIdRequest request) {
        return DataResult.Success(lineService.getLineById(request));
    }

    /**
     * 添加地铁线
     **/
    @Override
    public DataResult<Integer> addLine(AddLineRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.geographical-route.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(lineService.addLine(request));
    }

    /**
     * 根据ID更新地铁线信息
     **/
    @Override
    public DataResult<Integer> updateLine(UpdateLineRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.geographical-route.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(lineService.updateLine(request));
    }

    /**
     * 地铁线搜索
     **/
    @Override
    public DataResult<List<LinePo>> searchLine(SearchLineRequest request) {
        return DataResult.Success(lineService.searchLine(request));
    }

    @Override
    public DataResult<PageInfo<LinePo>> searchLinePage(SearchLineRequest request) {
        return DataResult.Success(lineService.searchLinePage(request));
    }

    /**
     * 根据地铁线ID列表批量删除地铁线
     **/
    @Override
    public DataResult<Integer> batchDeleteLine(BatchDeleteLineRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.geographical-route.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(lineService.batchDeleteLine(request));
    }

    /**
     * 检查地铁线名字是否存在
     **/
    @Override
    public DataResult<Boolean> checkLineName(CheckLineNameRequest request) {
        return DataResult.Success(lineService.checkLineName(request));
    }
}