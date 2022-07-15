package com.hdc.service.controller.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.officeZone.*;
import com.hdc.entity.po.baseInfo.OfficeZonePo;
import com.hdc.service.service.baseInfo.OfficeZoneService;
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
 * 写字楼片区
 * */
@Slf4j
@Controller
@RequestMapping("officeZone")
@Api(tags = "写字楼片区")
public class OfficeZoneController {

    @Autowired
    private OfficeZoneService  officeZoneService;

    @Autowired
    private APermissionService aPermissionService;

    @ApiOperation(value = "添加写字楼片区")
    @PostMapping("addOfficeZone")
    @ResponseBody
    public DataResult<Integer> addOfficeZone(@RequestBody AddOrUpdateOfficeZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.office-region.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(officeZoneService.addOfficeZone(request));
    }

    @ApiOperation(value = "更新写字楼片区")
    @PostMapping("updateOfficeZone")
    @ResponseBody
    public DataResult<Integer> updateOfficeZone(@RequestBody AddOrUpdateOfficeZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.office-region.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(officeZoneService.updateOfficeZone(request));
    }

    @ApiOperation(value = "根据写字楼片区id删除写字楼片区信息")
    @PostMapping("deleteOfficeZone")
    @ResponseBody
    public DataResult<Integer> deleteOfficeZone(@RequestBody DeleteOfficeZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.office-region.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(officeZoneService.deleteOfficeZone(request));
    }

    @ApiOperation(value = "检查写字楼片区名字是否存在")
    @PostMapping("checkOfficeZoneName")
    @ResponseBody
    public DataResult<Boolean> checkOfficeZoneName(@RequestBody CheckOfficeZoneNameRequest request)
    {
        return DataResult.Success(officeZoneService.checkOfficeZoneName(request));
    }

    @ApiOperation(value = "搜索写字楼片区")
    @PostMapping("searchOfficeZone")
    @ResponseBody
    public DataResult<List<OfficeZonePo>> searchOfficeZone(@RequestBody SearchOfficeZoneRequest request)
    {
        return DataResult.Success(officeZoneService.searchOfficeZone(request));
    }

    @ApiOperation(value = "根据城市id和片区id查询写字楼片区信息")
    @PostMapping("getOfficeZoneById")
    @ResponseBody
    public DataResult<OfficeZonePo> getOfficeZoneById(@RequestBody GetOfficeZoneByIdRequest request)
    {
        return DataResult.Success(officeZoneService.getOfficeZoneById(request));
    }
}