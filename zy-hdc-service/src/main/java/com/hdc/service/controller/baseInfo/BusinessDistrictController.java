package com.hdc.service.controller.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.businessDistrict.*;
import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.service.service.baseInfo.BusinessDistrictService;
import com.hdc.service.service.dubbo.APermissionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 住宅战区
 * */
@Slf4j
@Controller
@RequestMapping("businessDistrict")
@Api(tags  = "住宅战区")
public class BusinessDistrictController {
    @Autowired
    private BusinessDistrictService businessDistrictService;
    @Autowired
    private APermissionService aPermissionService;

    @ApiOperation(value = "添加住宅战区")
    @PostMapping("addBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> addBusinessDistrict(@RequestBody AddBusinessDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(businessDistrictService.addBusinessDistrict(request));
    }

    @ApiOperation(value = "更新住宅战区")
    @PostMapping("updateBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> updateBusinessDistrict(@RequestBody UpdateBusinessDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(businessDistrictService.updateBusinessDistrict(request));
    }

    @ApiOperation(value = "根据id更新住宅战区")
    @PostMapping("deleteBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> deleteBusinessDistrict(@RequestBody DeleteBusinessDistrictRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(businessDistrictService.deleteBusinessDistrict(request));
    }


    @ApiOperation(value = "检查住宅战区名字是否存在")
    @PostMapping("checkBusinessDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessDistrictName(@RequestBody CheckBusinessDistrictNameRequest request) {
        return DataResult.Success(businessDistrictService.checkBusinessDistrictName(request));
    }

    @ApiOperation(value = "获取所有住宅战区")
    @PostMapping("getAllBusinessDistrict")
    @ResponseBody
    public DataResult<List<BusinessDistrictPo>> getAllBusinessDistrict(@RequestBody GetAllBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.searchBusinessDistrict(request));
    }

    @ApiOperation(value = "搜索所有住宅战区")
    @PostMapping("searchBusinessDistrict")
    @ResponseBody
    public DataResult<PageInfo<BusinessDistrictPo>> searchBusinessDistrict(@RequestBody SearchBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.searchBusinessDistrict(request));
    }

    @ApiOperation(value = "根据id查询住宅战区")
    @PostMapping("getBusinessDistrictById")
    @ResponseBody
    public DataResult<BusinessDistrictPo> getBusinessDistrictById(@RequestBody GetBusinessDistrictByIdRequest request) {
        return DataResult.Success(businessDistrictService.getBusinessDistrictById(request));
    }


    @ApiOperation(value = "根据住宅战区id查询房源类型")
    @PostMapping("selectDistrictTypes")
    @ResponseBody
    public DataResult<List<EnumItemPo>> selectDistrictTypes(@RequestBody GetBusinessDistrictByIdRequest request) {
        return DataResult.Success(businessDistrictService.selectDistrictTypes(request));
    }
}