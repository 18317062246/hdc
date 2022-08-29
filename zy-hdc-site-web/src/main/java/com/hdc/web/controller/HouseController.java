package com.hdc.web.controller;

import com.alibaba.fastjson.JSONObject;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.estateFrame.BindHouseTypeImageRequest;
import com.hdc.entity.dto.request.estateFrame.QueryHouseTypeImageListRequest;
import com.hdc.entity.dto.request.estateFrame.QueryRoomGroupByFloorListRequest;
import com.hdc.entity.dto.request.house.*;
import com.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.hdc.entity.po.house.HousePropertyChiefPo;
import com.hdc.entity.po.house.ORMHouseIDPo;
import com.hdc.entity.vo.*;
import com.hdc.web.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/house")
public class HouseController {

    @Autowired
    private HouseService houseService;


    @PostMapping("/transfer")
    @ResponseBody
    public DataResult<Boolean> batchTransferHouse(@RequestBody BatchTransferHouseRequest request) {
        return houseService.batchTransferHouse(request);
    }

    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<RoomInfoView> queryRoomInfoList(@RequestBody SearchHouseRequest request) {
        PagingResult<RoomInfoView> pagingResult = houseService.queryRoomInfoList(request);
        return pagingResult;
    }

    @PostMapping("/detail")
    @ResponseBody
    public DataResult<RoomDetailView> queryRoomDetail(@RequestBody GetHouseByIdRequest request) {
        DataResult<RoomDetailView> dataResult = houseService.queryRoomDetail(request);
        return dataResult;
    }

    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editRoomDetail(@RequestBody RoomDetailView view) {
        DataResult<Boolean> dataResult = houseService.editRoomDetail(view);
        return dataResult;
    }

    @PostMapping("/batchSetLockHouse")
    @ResponseBody
    public DataResult<Boolean> batchSetLockHouse(@RequestBody BatchSetLockHouseRequest request){
        DataResult<Boolean> dataResult = houseService.batchSetLockHouse(request);
        return dataResult;
    }


    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteRoom(@RequestBody DeleteHouseRequest request) {
        DataResult<Boolean> dataResult = houseService.deleteRoom(request);
        return dataResult;
    }


/*    @PostMapping("/propertychief")
    @ResponseBody
    public DataResult<List<HousePropertyChiefPo>> housePropertyChief(@RequestBody HousePropertyChiefRequest request) {
*//*        List<HousePropertyChiefPo> a= (List<HousePropertyChiefPo>) JSONObject.parse("[{\"HouseKeyId\":\"edf2ed1e-1841-42f0-9d2c-0d5cac6143a2\",\"PropertyNo\":\"287772\",\"PropertyChiefKeyId\":\"5dfeba73-2291-4ed7-a98b-2937bd83d1ca\",\"PropertyChiefName\":\"西区事业部公共池1\",\"PropertyChiefDeptKeyId\":\"08020110-0005-5b5f-85dd-20fe51058a92\",\"PropertyChiefDept\":\"西区事业部\"},{\"HouseKeyId\":\"f8b72f5d-d8c8-46ce-80b5-7b6fd49a0bf4\",\"PropertyNo\":\"287771\",\"PropertyChiefKeyId\":\"5dfeba73-2291-4ed7-a98b-2937bd83d1ca\",\"PropertyChiefName\":\"西区事业部公共池\",\"PropertyChiefDeptKeyId\":\"08020110-0005-5b5f-85dd-20fe51058a93\",\"PropertyChiefDept\":\"西区事业部\"}]");
        return DataResult.Success(a);*//*
        return houseService.housePropertyChief(request);
    }*/

    @PostMapping("/getAPlusHouseMapping")
    @ResponseBody
    public DataResult<List<ORMHouseIDPo>> getAPlusHouseMapping(@RequestBody GetAPlusHouseMappingRequest request) {
        return houseService.getAPlusHouseMapping(request);
    }

    @PostMapping("/merge")
    @ResponseBody
    public DataResult<Boolean> mergeHouse(@RequestBody MergeHouseRequest request) {
        return houseService.mergeHouse(request);
    }



    @RequestMapping("/manage/list")
    public String buildingroommanagelist(Model output) {
        output.addAttribute("Title","销控列表");
        return "room/managelist";
    }

    @PostMapping("/groupbyfloor/list")
    @ResponseBody
    public PagingResult<RoomGroupByFloorView> queryRoomGroupByFloorList(@RequestBody QueryRoomGroupByFloorListRequest request){
        PagingResult<RoomGroupByFloorView> pagingResult = houseService.queryRoomGroupByFloorList(request);
        return pagingResult;
    }

    @PostMapping("/housetype/bindimage")
    @ResponseBody
    public DataResult<Boolean> bindHouseTypeImage(@RequestBody BindHouseTypeImageRequest request) {
        DataResult<Boolean> dataResult = houseService.bindHouseTypeImage(request);
        return dataResult;
    }

    @PostMapping("/batch/edit")
    @ResponseBody
    public DataResult<Boolean> batchEditRoomDetail(@RequestBody BatchUpdateHouseRequest request) {
        DataResult<Boolean> dataResult = houseService.batchEditRoomDetail(request);
        return dataResult;
    }

    @PostMapping("/housetype/image/list")
    @ResponseBody
    public PagingResult<HouseTypeImgView> queryHouseTypeImageList(@RequestBody QueryHouseTypeImageListRequest request){
        PagingResult<HouseTypeImgView> pagingResults= houseService.queryHouseTypeImageList(request);
        return pagingResults;
    }

    @PostMapping("/housetype/image/group/list")
    @ResponseBody
    public PagingResult<HouseTypeImageGroupView> queryHouseTypeImageGroupList(@RequestBody QueryHouseTypeImageListRequest request){
        PagingResult<HouseTypeImageGroupView> pagingResults= houseService.queryHouseTypeImageGroupList(request);
        return pagingResults;
    }

    @PostMapping("/housetypeimg")
    @ResponseBody
    public DataResult<List<EstateHouseTypeImgPo>> getHouseTypeImgById(@RequestBody GetHouseTypeImgByIdRequest request) {
        return houseService.getHouseTypeImgById(request);
    }




}
