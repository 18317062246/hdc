package com.hdc.service.controller.estate;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.uplinkInfo.AddOrUpdateBuildingUplinkInfoRequest;
import com.hdc.entity.dto.request.uplinkInfo.GetBuildingUplinkInfoByBuildingIdRequest;
import com.hdc.entity.po.building.BuildingUplinkInfoPo;
import com.hdc.service.service.estate.UplinkInfoService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 *  附加工商写字楼信息
 * */
@Slf4j
@Controller
@RequestMapping("uplinkInfo")
public class UplinkInfoController {
    @Autowired
    private UplinkInfoService uplinkInfoService;

    /**
     * 添加/修改 栋座表附加工商写字楼信息
     */
    @ApiOperation(value = "添加/修改 栋座表附加工商写字楼信息")
    @PostMapping("addOrUpdateBuildingUplinkInfo")
    @ResponseBody
    public DataResult<Long> addOrUpdateBuildingUplinkInfo(@RequestBody AddOrUpdateBuildingUplinkInfoRequest request) {
        return DataResult.Success(uplinkInfoService.addOrUpdateBuildingUplinkInfo(request));
    }

    /**
     * 获取 栋座盘表附加工商写字楼信息
     */
    @ApiOperation(value = "获取 栋座盘表附加工商写字楼信息")
    @PostMapping("getBuildingUplinkInfoByBuildingId")
    @ResponseBody
    public DataResult<BuildingUplinkInfoPo> getBuildingUplinkInfoByBuildingId(@RequestBody GetBuildingUplinkInfoByBuildingIdRequest request) {
        return DataResult.Success(uplinkInfoService.getBuildingUplinkInfoByBuildingId(request));
    }
}