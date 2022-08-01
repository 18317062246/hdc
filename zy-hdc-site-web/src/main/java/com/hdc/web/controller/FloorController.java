package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.vo.BuildingFloorInfoView;
import com.hdc.web.service.FloorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/floor")
public class FloorController {

    @Autowired
    private FloorService floorService;


    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(@RequestBody GetBuildingFloorByBuildingIdRequest request) {
        PagingResult<BuildingFloorInfoView> pagingResult = floorService.queryBuildingFloorInfoList(request);
        return pagingResult;
    }


    @PostMapping("/detail")
    @ResponseBody
    public DataResult<BuildingFloorPo> queryBuildingFloorDetail(@RequestBody GetBuildingFloorByFloorIdRequest request) {
        DataResult<BuildingFloorPo> dataResult = floorService.queryBuildingFloorDetail(request);
        return dataResult;
    }

    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody AddBuildingFloorRequest view) {
        DataResult<Boolean> dataResult = floorService.editBuildingFloorDetail(view);
        return dataResult;
    }

    @PostMapping("/detail/batch/edit")
    @ResponseBody
    public DataResult<Boolean> batchEditBuildingFloorDetail(@RequestBody BatchAddOrUpdateBuildingFloorRequest request) {
        DataResult<Boolean> dataResult = floorService.batchEditBuildingFloorDetail(request);
        return dataResult;
    }

    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteBuildingFloor(@RequestBody DeleteBuildingFloorRequest request) {
        DataResult<Boolean> dataResult = floorService.deleteBuildingFloor(request);
        return dataResult;
    }

    @PostMapping("/batchgenerate")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuildingFloor(@RequestBody BatchGenerateBuildingFloorRequest request) {
        return floorService.batchGenerateBuildingFloor(request);
    }




}
