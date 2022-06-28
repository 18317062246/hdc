package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IDistrictDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.district.*;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.service.service.baseInfo.DistrictService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IDistrictDubboService.class)
public class DistrictDubboService  implements IDistrictDubboService {
    @Autowired
    private DistrictService districtService;

    @Autowired
    private APermissionService aPermissionService;

    /**
     * 根据行政区ID查找行政区
     */
    @Override
    public DataResult<DistrictPo> gtDistrictById(GetDistrictByIdRequest request) {
        return DataResult.Success(districtService.getDistrictById(request));
    }

    /**
     * 添加行政区
     */
    @Override
    public DataResult<Integer> addDistrict(AddDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(districtService.addDistrict(request));
    }

    /**
     * 根据ID更新行政区信息
     */
    @Override
    public DataResult<Integer> updateDistrict(UpdateDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(districtService.updateDistrict(request));
    }

    /**
     * 行政区搜索
     */
    @Override
    public DataResult<PageInfo<DistrictPo>> searchDistrict(SearchDistrictRequest request) {
        return DataResult.Success(districtService.searchDistrict(request));
    }

    /**
     * 获取行政区
     */
    @Override
    public DataResult<List<DistrictPo>> getAllDistrict(GetAllDistrictRequest request) {
        return DataResult.Success(districtService.getAllDistrict(request));
    }

    /**
     * 根据行政区ID删除行政区
     */
    @Override
    public DataResult<Integer> deleteDistrictById(DeleteDistrictByIdRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(districtService.deleteDistrictById(request));
    }

    /**
     * 检查行政区名字是否存在
     */
    @Override
    public DataResult<Boolean> checkDistrictName(CheckDistrictNameRequest request) {
        return DataResult.Success(districtService.checkDistrictName(request));
    }
}
