package com.hdc.web.controller;

import com.alibaba.fastjson.JSONObject;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.building.*;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.dto.request.estate.DeleteEstateRequest;
import com.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.hdc.entity.dto.request.estate.TransferEstateRequest;
import com.hdc.entity.dto.request.estateFrame.BindHouseTypeImageRequest;
import com.hdc.entity.dto.request.estateFrame.QueryHouseTypeImageListRequest;
import com.hdc.entity.dto.request.estateFrame.QueryRoomGroupByFloorListRequest;
import com.hdc.entity.dto.request.file.ImportEstateReguest;
import com.hdc.entity.dto.request.house.*;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.hdc.entity.po.house.HousePropertyChiefPo;
import com.hdc.entity.vo.*;
import com.hdc.web.service.EstateFrameService;
import io.swagger.annotations.ApiOperation;
import org.omg.CORBA.Object;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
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

    @RequestMapping("/manage/edit")
    public String manageEdit(Model output,Integer estateID) {
        output.addAttribute("Title", estateID == null ? "楼盘框架新增" : "楼盘框架编辑");
        return "estateframe/manageedit";
    }

    @RequestMapping("/village/search")
    public String searchVillage(Model output) {
        output.addAttribute("Title","查询磐石小区");
        return "estateframe/village/search";
    }

    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<CommunityInfoView> queryCommunityInfoList(@RequestBody SearchEstateRequest request) {
        PagingResult<CommunityInfoView> pagingResult = estateFrameService.queryCommunityInfos(request);
        return pagingResult;
    }



    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView communityDetailView) {
        DataResult<Boolean> dataResult = estateFrameService.editCommunityDetail(communityDetailView);
        return dataResult;
    }

    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteCommunity(@RequestBody DeleteEstateRequest request){
        return estateFrameService.deleteCommunity(request);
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

    @PostMapping("/transfer")
    @ResponseBody
    public DataResult<Boolean> transferEstate(@RequestBody TransferEstateRequest request) {
        DataResult<Boolean> dataResult =estateFrameService.transferEstate(request);
        return dataResult;
    }

    @PostMapping("/estate/import")
    @ResponseBody
    public DataResult<Boolean>  importEstate(@RequestBody ImportEstateReguest request){
        DataResult<Boolean> dataResult = estateFrameService.importEstate(request);
        return dataResult;
    }



/*    @RequestMapping("/building/manage/list")
    public String buildingmanagelist(Model output) {
        output.addAttribute("Title","楼盘框架栋座列表");
        return "estateframe/building/managelist";
    }

    @PostMapping("/building/batchlock")
    @ResponseBody
    public DataResult<Boolean> batchSetLockBuilding(@RequestBody BatchSetLockBuildingRequest request) {
        return estateFrameService.batchSetLockBuilding(request);
    }

    @PostMapping("/building/batchGenerate")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuilding(@RequestBody BatchGenerateBuildingRequest request) {
        return estateFrameService.batchGenerateBuilding(request);
    }

    @PostMapping("/building/transfer")
    @ResponseBody
    public DataResult<Boolean> batchTransferBuilding(@RequestBody BatchTransferBuildingRequest request) {
        return estateFrameService.batchTransferBuilding(request);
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
    public DataResult<Boolean> deleteEstateFrameBuilding(@RequestBody DeleteBuildingRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.deleteEstateFrameBuilding(request);
        return dataResult;
    }

    @PostMapping("/building/merge")
    @ResponseBody
    public DataResult<Boolean> batchMergeBuilding(@RequestBody BatchMergeBuildingRequest request) {
        return estateFrameService.batchMergeBuilding(request);
    }

    @PostMapping("/building/completeyear/update")
    @ResponseBody
    public DataResult<Boolean> updateBuildingCompleteYear(@RequestBody UpdateBuildingCompleteYearRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.updateBuildingCompleteYear(request);
        return dataResult;
    }*/

/*    @PostMapping("/building/floor/info/list")
    @ResponseBody
    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(@RequestBody GetBuildingFloorByBuildingIdRequest request) {
        PagingResult<BuildingFloorInfoView> pagingResult = estateFrameService.queryBuildingFloorInfoList(request);
        return pagingResult;
    }


    @PostMapping("/building/floor/detail")
    @ResponseBody
    public DataResult<BuildingFloorPo> queryBuildingFloorDetail(@RequestBody GetBuildingFloorByFloorIdRequest request) {
        DataResult<BuildingFloorPo> dataResult = estateFrameService.queryBuildingFloorDetail(request);
        return dataResult;
    }

    @PostMapping("/building/floor/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody AddBuildingFloorRequest view) {
        DataResult<Boolean> dataResult = estateFrameService.editBuildingFloorDetail(view);
        return dataResult;
    }

    @PostMapping("/building/floor/detail/batch/edit")
    @ResponseBody
    public DataResult<Boolean> batchEditBuildingFloorDetail(@RequestBody BatchAddOrUpdateBuildingFloorRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.batchEditBuildingFloorDetail(request);
        return dataResult;
    }

    @PostMapping("/building/floor/delete")
    @ResponseBody
    public DataResult<Boolean> deleteBuildingFloor(@RequestBody DeleteBuildingFloorRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.deleteBuildingFloor(request);
        return dataResult;
    }

    @PostMapping("/building/floor/batchgenerate")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuildingFloor(@RequestBody BatchGenerateBuildingFloorRequest request) {
        return estateFrameService.batchGenerateBuildingFloor(request);
    }*/

/*
    @PostMapping("/room/transfer")
    @ResponseBody
    public DataResult<Boolean> batchTransferHouse(@RequestBody BatchTransferHouseRequest request) {
        return estateFrameService.batchTransferHouse(request);
    }

    @PostMapping("/room/info/list")
    @ResponseBody
    public PagingResult<RoomInfoView> queryRoomInfoList(@RequestBody SearchHouseRequest request) {
        PagingResult<RoomInfoView> pagingResult = estateFrameService.queryRoomInfoList(request);
        return pagingResult;
    }

    @PostMapping("/room/detail")
    @ResponseBody
    public DataResult<RoomDetailView> queryRoomDetail(@RequestBody GetHouseByIdRequest request) {
        DataResult<RoomDetailView> dataResult = estateFrameService.queryRoomDetail(request);
        return dataResult;
    }

    @PostMapping("/room/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editRoomDetail(@RequestBody RoomDetailView view) {
        DataResult<Boolean> dataResult = estateFrameService.editRoomDetail(view);
        return dataResult;
    }

    @PostMapping("/room/batchSetLockHouse")
    @ResponseBody
    public DataResult<Boolean> batchSetLockHouse(@RequestBody BatchSetLockHouseRequest request){
        DataResult<Boolean> dataResult = estateFrameService.batchSetLockHouse(request);
        return dataResult;
    }


    @PostMapping("/room/delete")
    @ResponseBody
    public DataResult<Boolean> deleteRoom(@RequestBody DeleteHouseRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.deleteRoom(request);
        return dataResult;
    }


    @PostMapping("/room/propertychief")
    @ResponseBody
    public DataResult<List<HousePropertyChiefPo>> housePropertyChief(@RequestBody HousePropertyChiefRequest request) {
        List<HousePropertyChiefPo> a= (List<HousePropertyChiefPo>) JSONObject.parse("[{\"HouseKeyId\":\"edf2ed1e-1841-42f0-9d2c-0d5cac6143a2\",\"PropertyNo\":\"287772\",\"PropertyChiefKeyId\":\"5dfeba73-2291-4ed7-a98b-2937bd83d1ca\",\"PropertyChiefName\":\"西区事业部公共池1\",\"PropertyChiefDeptKeyId\":\"08020110-0005-5b5f-85dd-20fe51058a92\",\"PropertyChiefDept\":\"西区事业部\"},{\"HouseKeyId\":\"f8b72f5d-d8c8-46ce-80b5-7b6fd49a0bf4\",\"PropertyNo\":\"287771\",\"PropertyChiefKeyId\":\"5dfeba73-2291-4ed7-a98b-2937bd83d1ca\",\"PropertyChiefName\":\"西区事业部公共池\",\"PropertyChiefDeptKeyId\":\"08020110-0005-5b5f-85dd-20fe51058a93\",\"PropertyChiefDept\":\"西区事业部\"}]");
        return DataResult.Success(a);
        //return estateFrameService.housePropertyChief(request);
    }

    @PostMapping("/room/merge")
    @ResponseBody
    public DataResult<Boolean> mergeHouse(@RequestBody MergeHouseRequest request) {
        return estateFrameService.mergeHouse(request);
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

    @PostMapping("/housetype/bindimage")
    @ResponseBody
    public DataResult<Boolean> bindHouseTypeImage(@RequestBody BindHouseTypeImageRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.bindHouseTypeImage(request);
        return dataResult;
    }

    @PostMapping("/room/batch/edit")
    @ResponseBody
    public DataResult<Boolean> batchEditRoomDetail(@RequestBody BatchUpdateHouseRequest request) {
        DataResult<Boolean> dataResult = estateFrameService.batchEditRoomDetail(request);
        return dataResult;
    }

    @PostMapping("/housetype/image/list")
    @ResponseBody
    public PagingResult<HouseTypeImgView> queryHouseTypeImageList(@RequestBody QueryHouseTypeImageListRequest request){
        PagingResult<HouseTypeImgView> pagingResults= estateFrameService.queryHouseTypeImageList(request);
        return pagingResults;
    }

    @PostMapping("/housetype/image/group/list")
    @ResponseBody
    public PagingResult<HouseTypeImageGroupView> queryHouseTypeImageGroupList(@RequestBody QueryHouseTypeImageListRequest request){
        PagingResult<HouseTypeImageGroupView> pagingResults= estateFrameService.queryHouseTypeImageGroupList(request);
        return pagingResults;
    }

    @PostMapping("/room/housetypeimg")
    @ResponseBody
    public DataResult<List<EstateHouseTypeImgPo>> getHouseTypeImgById(@RequestBody GetHouseTypeImgByIdRequest request) {
        return estateFrameService.getHouseTypeImgById(request);
    }
*/




}
