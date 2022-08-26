package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IBusinessDistrictDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.businessDistrict.*;
import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.service.service.baseInfo.BusinessDistrictService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IBusinessDistrictDubboService.class)
public class BusinessDistrictDubboService implements IBusinessDistrictDubboService {

    @Autowired
    private BusinessDistrictService businessDistrictService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 添加住宅战区
     */
    @Override
    public DataResult<Boolean> addBusinessDistrict(AddBusinessDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(businessDistrictService.addBusinessDistrict(request));
    }

    /**
     * 更新住宅战区
     */
    @Override
    public DataResult<Boolean> updateBusinessDistrict(UpdateBusinessDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(businessDistrictService.updateBusinessDistrict(request));
    }


    /**
     * 根据id更新住宅战区
     */
    @Override
    public DataResult<Boolean> deleteBusinessDistrict(DeleteBusinessDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(businessDistrictService.deleteBusinessDistrict(request));
    }


    /**
     * 检查住宅战区名字是否存在
     */
    @Override
    public DataResult<Boolean> checkBusinessDistrictName(CheckBusinessDistrictNameRequest request) {
        return DataResult.Success(businessDistrictService.checkBusinessDistrictName(request));
    }


    /**
     * 获取所有住宅战区
     */
    @Override
    public DataResult<List<BusinessDistrictPo>> getAllBusinessDistrict(GetAllBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.searchBusinessDistrict(request));
    }


    /**
     * 搜索所有住宅战区
     */
    @Override
    public DataResult<PageInfo<BusinessDistrictPo>> searchBusinessDistrict(SearchBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.searchBusinessDistrict(request));
    }


    /**
     * 根据id查询住宅战区
     */
    @Override
    public DataResult<BusinessDistrictPo> getBusinessDistrictById(GetBusinessDistrictByIdRequest request) {
        return DataResult.Success(businessDistrictService.getBusinessDistrictById(request));
    }

    /**
     * 根据住宅战区id查询房源类型
     *
     * @param request
     */
    @Override
    public DataResult<List<EnumItemPo>> selectDistrictTypes(GetBusinessDistrictByIdRequest request) {
        return DataResult.Success(businessDistrictService.selectDistrictTypes(request));
    }
}