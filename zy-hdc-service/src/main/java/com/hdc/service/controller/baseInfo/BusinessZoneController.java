package com.hdc.service.controller.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.businessZone.*;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import com.hdc.service.service.baseInfo.BusinessZoneService;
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

/**
 * 地理片区
 * */
@Slf4j
@Controller
@RequestMapping("businessZone")
@Api(tags  = "地理片区")
public class BusinessZoneController {
    @Autowired
    private BusinessZoneService  businessZoneService;
    @Autowired
    private APermissionService aPermissionService;

    @ApiOperation(value = "添加地理片区")
    @PostMapping("addBusinessZone")
    @ResponseBody
    public DataResult<Integer> addBusinessZone(@RequestBody AddBusinessZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(businessZoneService.addBusinessZone(request));
    }

    @ApiOperation(value = "更新地理片区")
    @PostMapping("updateBusinessZone")
    @ResponseBody
    public DataResult<Integer> updateBusinessZone(@RequestBody UpdateBusinessZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(businessZoneService.updateBusinessZone(request));
    }

    @ApiOperation(value = "根据地理片区id删除地理片区信息")
    @PostMapping("deleteBusinessZone")
    @ResponseBody
    public DataResult<Integer> deleteBusinessZone(@RequestBody DeleteBusinessZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.centa-net-district.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(businessZoneService.deleteBusinessZone(request));
    }


    @ApiOperation(value = "检查地理片区名字是否存在")
    @PostMapping("checkBusinessZoneName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessZoneName(@RequestBody CheckBusinessZoneNameRequest request)
    {
        return DataResult.Success(businessZoneService.checkBusinessZoneName(request));
    }

    @ApiOperation(value = "搜索地理片区")
    @PostMapping("searchBusinessZone")
    @ResponseBody
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(@RequestBody SearchBusinessZoneRequest request)
    {
        return DataResult.Success(businessZoneService.searchBusinessZone(request));
    }

    @ApiOperation(value = "根据城市id和片区id查询地理片区信息")
    @PostMapping("getBusinessZoneById")
    @ResponseBody
    public DataResult<BusinessZonePo> getBusinessZoneById(@RequestBody GetBusinessZoneByIdRequest request)
    {
        return DataResult.Success(businessZoneService.getBusinessZoneById(request));
    }
}