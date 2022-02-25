package com.hdc.service.controller.BaseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.BuildingStreet.AddOrUpdateBuildingStreetRequest;
import com.hdc.entity.dto.request.BuildingStreet.GetBuildingStreetByBuildingIdRequest;
import com.hdc.entity.po.BaseInfo.BuildingStreetPo;
import com.hdc.service.service.BaseInfo.BuildingStreetService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 栋座街道
 * */
@Slf4j
@Controller
@RequestMapping("buildingStreet")
public class BuildingStreetController {
    @Autowired
    private BuildingStreetService buildingStreetService;

    @ApiOperation(value = "根据BuildingID查找街道关联信息")
    @PostMapping("getBuildingStreetByBuildingId")
    @ResponseBody
    public DataResult<List<BuildingStreetPo>> getBuildingStreetByBuildingId(@RequestBody GetBuildingStreetByBuildingIdRequest request) {
        return DataResult.Success(buildingStreetService.getBuildingStreetByBuildingId(request));
    }

    @ApiOperation(value = "添加/修改/删除栋座街道关联信息")
    @PostMapping("addOrUpdateBuildingStreet")
    @ResponseBody
    public DataResult<Boolean> addOrUpdateBuildingStreet(@RequestBody AddOrUpdateBuildingStreetRequest request) {
        return DataResult.Success(buildingStreetService.addOrUpdateBuildingStreet(request) > 0);
    }
}