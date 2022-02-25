package com.hdc.service.controller.BaseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.BusinessZone.*;
import com.hdc.entity.po.BaseInfo.BusinessZonePo;
import com.hdc.service.service.BaseInfo.BusinessZoneService;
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
 * 地理片区
 * */
@Slf4j
@Controller
@RequestMapping("BusinessZone")
public class BusinessZoneController {
    @Autowired
    private BusinessZoneService  businessZoneService;

    @ApiOperation(value = "添加地理片区")
    @PostMapping("AddBusinessZone")
    @ResponseBody
    public DataResult<Integer> AddBusinessZone(@RequestBody AddBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.addBusinessZone(request));
    }

    @ApiOperation(value = "更新地理片区")
    @PostMapping("UpdateBusinessZone")
    @ResponseBody
    public DataResult<Integer> UpdateBusinessZone(@RequestBody UpdateBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.updateBusinessZone(request));
    }

    @ApiOperation(value = "根据地理片区id删除地理片区信息")
    @PostMapping("DeleteBusinessZone")
    @ResponseBody
    public DataResult<Integer> DeleteBusinessZone(@RequestBody DeleteBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.deleteBusinessZone(request));
    }


    @ApiOperation(value = "检查地理片区名字是否存在")
    @PostMapping("CheckBusinessZoneName")
    @ResponseBody
    public DataResult<Boolean> CheckBusinessZoneName(@RequestBody CheckBusinessZoneNameRequest request)
    {
        return DataResult.Success(businessZoneService.checkBusinessZoneName(request));
    }

    @ApiOperation(value = "搜索地理片区")
    @PostMapping("SearchBusinessZone")
    @ResponseBody
    public DataResult<List<BusinessZonePo>> SearchBusinessZone(@RequestBody SearchBusinessZoneRequest request)
    {
        return DataResult.Success(businessZoneService.searchBusinessZone(request));
    }

    @ApiOperation(value = "根据城市id和片区id查询地理片区信息")
    @PostMapping("GetBusinessZoneById")
    @ResponseBody
    public DataResult<BusinessZonePo> GetBusinessZoneById(@RequestBody GetBusinessZoneByIdRequest request)
    {
        return DataResult.Success(businessZoneService.getBusinessZoneById(request));
    }
}