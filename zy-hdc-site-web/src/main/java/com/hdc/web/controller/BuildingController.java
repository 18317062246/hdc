package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.*;
import com.hdc.entity.vo.EstateFrameBuildingDetailView;
import com.hdc.entity.vo.EstateFrameBuildingInfoView;
import com.hdc.web.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/building")
public class BuildingController {

    @Autowired
    private BuildingService buildingService;



    @RequestMapping("/manage/list")
    public String buildingmanagelist(Model output) {
        output.addAttribute("Title","楼盘框架栋座列表");
        return "estateframe/building/managelist";
    }

    @PostMapping("/batchlock")
    @ResponseBody
    public DataResult<Boolean> batchSetLockBuilding(@RequestBody BatchSetLockBuildingRequest request) {
        return buildingService.batchSetLockBuilding(request);
    }

    @PostMapping("/batchGenerate")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuilding(@RequestBody BatchGenerateBuildingRequest request) {
        return buildingService.batchGenerateBuilding(request);
    }

    @PostMapping("/transfer")
    @ResponseBody
    public DataResult<Boolean> batchTransferBuilding(@RequestBody BatchTransferBuildingRequest request) {
        return buildingService.batchTransferBuilding(request);
    }

    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<EstateFrameBuildingInfoView> queryEstateFrameBuildingInfoList(@RequestBody SearchBuildingRequest request) {
        PagingResult<EstateFrameBuildingInfoView> pagingResult = buildingService.queryEstateFrameBuildingInfoList(request);
        return pagingResult;
    }

    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editEstateFrameBuildingDetail(@RequestBody List<EstateFrameBuildingDetailView> views) {
        DataResult<Boolean> dataResult = buildingService.editEstateFrameBuildingDetail(views);
        return dataResult;
    }

    @PostMapping("/detail")
    @ResponseBody
    public DataResult<EstateFrameBuildingDetailView> queryEstateFrameBuildingDetail(@RequestBody GetBuildingByIdRequest request) {
        DataResult<EstateFrameBuildingDetailView> dataResult = buildingService.queryEstateFrameBuildingDetail(request);
        return dataResult;
    }

    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteEstateFrameBuilding(@RequestBody DeleteBuildingRequest request) {
        DataResult<Boolean> dataResult = buildingService.deleteEstateFrameBuilding(request);
        return dataResult;
    }

    @PostMapping("/merge")
    @ResponseBody
    public DataResult<Boolean> batchMergeBuilding(@RequestBody BatchMergeBuildingRequest request) {
        return buildingService.batchMergeBuilding(request);
    }

    @PostMapping("/completeyear/update")
    @ResponseBody
    public DataResult<Boolean> updateBuildingCompleteYear(@RequestBody UpdateBuildingCompleteYearRequest request) {
        DataResult<Boolean> dataResult = buildingService.updateBuildingCompleteYear(request);
        return dataResult;
    }





}
