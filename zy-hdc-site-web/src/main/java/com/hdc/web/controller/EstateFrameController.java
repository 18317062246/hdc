package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.hdc.entity.dto.request.building.SearchBuildingRequest;
import com.hdc.entity.dto.request.buildingFloor.GetBuildingFloorByBuildingIdRequest;
import com.hdc.entity.dto.request.community.QueryEstateFrameInfoListRequest;
import com.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.hdc.entity.dto.request.estateFrame.*;
import com.hdc.entity.dto.request.house.SearchHouseRequest;
import com.hdc.entity.vo.*;
import com.hdc.web.service.EstateFrameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/estateframe")
public class EstateFrameController {

    @Autowired
    private EstateFrameService estateFrameService;

    @RequestMapping("/manage/list")
    public String managelist(Model output) {
        output.addAttribute("Title","楼盘框架列表");
        return "estateframe/managelist";
    }

    @RequestMapping("/info/list")
    @ResponseBody
    public PagingResult<EstateFrameInfoView> queryEstateFrameInfolist(@RequestBody QueryEstateFrameInfoListRequest request) {
        PagingResult<EstateFrameInfoView> estateFrameInfos= estateFrameService.queryEstateFrameInfos(request);
        return estateFrameInfos;
    }


    @RequestMapping("/manage/edit")
    public String manageEdit(Model output,Integer estateID) {
        output.addAttribute("Title", estateID == null ? "楼盘框架新增" : "楼盘框架编辑");
        return "estateframe/manageedit";
    }

    /**
     * 楼盘详情
     * @param request
     * @return
     */
    @PostMapping("/detail")
    @ResponseBody
    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(@RequestBody GetEstateByIdRequest request) {
        DataResult<EstateFrameDetailView> dataResult = estateFrameService.queryEstateFrameDetail(request);
        return dataResult;
    }

    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editEstateFrameDetail(@RequestBody EstateFrameDetailView estateFrameDetailView) {
        DataResult<Boolean> dataResult = estateFrameService.editEstateFrameDetail(estateFrameDetailView);
        return dataResult;
    }

    @RequestMapping("/building/manage/list")
    public String buildingmanagelist(Model output) {
        output.addAttribute("Title","楼盘框架栋座列表");
        return "estateframe/building/managelist";
    }

    @PostMapping("/building/info/list")
    @ResponseBody
    public PagingResult<EstateFrameBuildingInfoView> queryEstateFrameBuildingInfoList(@RequestBody SearchBuildingRequest request) {
        PagingResult<EstateFrameBuildingInfoView> pagingResult = estateFrameService.queryEstateFrameBuildingInfoList(request);
        return pagingResult;
    }

    @PostMapping("/building/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editEstateFrameBuildingDetail(@RequestBody List<EstateFrameBuildingDetailView> views) {
        DataResult<Boolean> dataResult = estateFrameService.editEstateFrameBuildingDetail(views);
        return dataResult;
    }

    @PostMapping("/building/detail")
    @ResponseBody
    public DataResult<EstateFrameBuildingDetailView> queryEstateFrameBuildingDetail(@RequestBody GetBuildingByIdRequest request) {
        DataResult<EstateFrameBuildingDetailView> dataResult = estateFrameService.queryEstateFrameBuildingDetail(request);
        return dataResult;
    }

    @PostMapping("/building/delete")
    @ResponseBody
    public DataResult<Boolean> deleteEstateFrameBuilding(@RequestBody DelEstateFrameBuildingRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.deleteEstateFrameBuilding(request);
        return dataResult;
    }


    @PostMapping("/building/floor/info/list")
    @ResponseBody
    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(@RequestBody GetBuildingFloorByBuildingIdRequest request) {
        PagingResult<BuildingFloorInfoView> pagingResult = estateFrameService.queryBuildingFloorInfoList(request);
        return pagingResult;
    }


    @PostMapping("/building/floor/detail")
    @ResponseBody
    public DataResult<BuildingFloorDetailView> queryBuildingFloorDetail(Integer floorID) {
        DataResult<BuildingFloorDetailView> dataResult = estateFrameService.queryBuildingFloorDetail(floorID);
        return dataResult;
    }

    @PostMapping("/building/floor/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody BuildingFloorDetailView view) {
        DataResult<Boolean> dataResult = estateFrameService.editBuildingFloorDetail(view);
        return dataResult;
    }

    @PostMapping("/building/floor/detail/batch/edit")
    @ResponseBody
    public DataResult<Boolean> batchEditBuildingFloorDetail(@RequestBody BatchEditBuildingFloorDetailRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.batchEditBuildingFloorDetail(request);
        return dataResult;
    }

    @PostMapping("/building/floor/delete")
    @ResponseBody
    public DataResult<Boolean> deleteBuildingFloor(@RequestBody DelBuildingFloorRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.deleteBuildingFloor(request);

        return dataResult;
    }

    @PostMapping("/room/info/list")
    @ResponseBody
    public PagingResult<RoomInfoView> queryRoomInfoList(@RequestBody SearchHouseRequest request) {
        PagingResult<RoomInfoView> pagingResult = estateFrameService.queryRoomInfoList(request);
        return pagingResult;
    }

    @PostMapping("/room/detail")
    @ResponseBody
    public DataResult<RoomDetailView> queryRoomDetail(String roomCode) {
        DataResult<RoomDetailView> dataResult = estateFrameService.queryRoomDetail(roomCode);
        return dataResult;
    }

    @PostMapping("/room/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editRoomDetail(@RequestBody RoomDetailView view) {
        DataResult<Boolean> dataResult = estateFrameService.editRoomDetail(view);
        return dataResult;
    }

    @PostMapping("/room/delete")
    @ResponseBody
    public DataResult<Boolean> deleteRoom(@RequestBody DelRoomRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.deleteRoom(request);
        return dataResult;
    }

    @PostMapping("/carport/info/list")
    @ResponseBody
    public PagingResult<CarportInfoView> queryCarportInfoList(@RequestBody SearchHouseRequest request) {
        PagingResult<CarportInfoView> pagingResult = estateFrameService.queryCarportInfoList(request);
        return pagingResult;
    }

    @PostMapping("/carport/detail")
    @ResponseBody
    public DataResult<CarportDetailView> queryCarportDetail(String carportCode) {
        DataResult<CarportDetailView> dataResult = estateFrameService.queryCarportDetail(carportCode);
        return dataResult;
    }

    @PostMapping("/carport/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editCarportDetail(@RequestBody CarportDetailView view) {
        DataResult<Boolean> dataResult = estateFrameService.editCarportDetail(view);
        return dataResult;
    }

    @PostMapping("/carport/delete")
    @ResponseBody
    public DataResult<Boolean> deleteCarport(@RequestBody DelCarportRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.deleteCarport(request);

        return dataResult;
    }

    @RequestMapping("/building/room/manage/list")
    public String buildingroommanagelist(Model output) {
        output.addAttribute("Title","销控列表");
        return "estateframe/building/room/managelist";
    }

    @PostMapping("/room/groupbyfloor/list")
    @ResponseBody
    public PagingResult<RoomGroupByFloorView> queryRoomGroupByFloorList(@RequestBody QueryRoomGroupByFloorListRequest request){
        PagingResult<RoomGroupByFloorView> pagingResult = estateFrameService.queryRoomGroupByFloorList(request);
        return pagingResult;
    }

    @PostMapping("/housemodel/bindimage")
    @ResponseBody
    public DataResult<Boolean> bindHouseModelImage(@RequestBody BindHouseModelImageRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.bindHouseModelImage(request);
        return dataResult;
    }

    @PostMapping("/room/batch/edit")
    @ResponseBody
    public DataResult<Boolean> batchEditRoomDetail(@RequestBody BatchEditRoomRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.batchEditRoomDetail(request);
        return dataResult;
    }
}
