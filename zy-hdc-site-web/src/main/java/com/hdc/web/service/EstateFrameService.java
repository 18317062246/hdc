package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.DeleteBuildingRequest;
import com.hdc.entity.dto.request.building.EditBuildingRequest;
import com.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.hdc.entity.dto.request.building.SearchBuildingRequest;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.hdc.entity.dto.request.estateFrame.BindHouseModelImageRequest;
import com.hdc.entity.dto.request.estateFrame.QueryRoomGroupByFloorListRequest;
import com.hdc.entity.dto.request.house.*;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.house.GenerateHousePo;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.vo.*;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class EstateFrameService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;


    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(GetEstateByIdRequest request){

        DataResult<EstatePo> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEBYID, request, result.getClass());
        return ConvertUtils.EstatePoToCommunityDetailView(result) ;
    }


    public PagingResult<EstateFrameBuildingInfoView> queryEstateFrameBuildingInfoList(SearchBuildingRequest request){
        DataResult<PageInfo<BuildingPo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_SEARCHBUILDING, request, result.getClass());
        return ConvertUtils.BuildingPosToEstateFrameBuildingInfoViews(result) ;
    }

    public DataResult<Boolean> editEstateFrameBuildingDetail(List<EstateFrameBuildingDetailView> views){
        DataResult<Boolean> result = new DataResult<>();
        for (EstateFrameBuildingDetailView view : views){
            if(view.getEstateID()>0){
                EditBuildingRequest editBuildingRequest=new EditBuildingRequest();
                BuildingPo buildingPo=new BuildingPo();
                buildingPo.setBuildingName(view.getBuildingName());

                editBuildingRequest.setModel(buildingPo);

                result = restTemplateUtils.post("", editBuildingRequest, result.getClass());
            }
        }



        return result;
    }

    public DataResult<EstateFrameBuildingDetailView> queryEstateFrameBuildingDetail(GetBuildingByIdRequest request){

        DataResult<BuildingPo> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_GETBUILDINGBYID, request, result.getClass());
        DataResult<EstateFrameBuildingDetailView> estateFrameBuildingDetailViewDataResult= ConvertUtils.BuildingPoToEstateFrameBuildingDetailView(result) ;

        if(estateFrameBuildingDetailViewDataResult.getResultNo()==0){
            if(estateFrameBuildingDetailViewDataResult.getResult()!=null){
                GetEstateByIdRequest getEstateByIdRequest=new GetEstateByIdRequest();
                getEstateByIdRequest.setEstateId(estateFrameBuildingDetailViewDataResult.getResult().getEstateID());
                DataResult<EstateFrameDetailView> estateFrameDetailViewDataResult=  queryEstateFrameDetail(getEstateByIdRequest);
                if(estateFrameDetailViewDataResult.getResultNo()==0){
                    if(estateFrameDetailViewDataResult.getResult()!=null){
                        estateFrameBuildingDetailViewDataResult.getResult().setEstateName(estateFrameDetailViewDataResult.getResult().getEstateName());
                        estateFrameBuildingDetailViewDataResult.getResult().setDistrictName(estateFrameDetailViewDataResult.getResult().getDistrictName());
                        estateFrameBuildingDetailViewDataResult.getResult().setZoneName(estateFrameDetailViewDataResult.getResult().getZoneName());
                    }
                }
            }
        }
        return estateFrameBuildingDetailViewDataResult;
    }

    public DataResult<Boolean> deleteEstateFrameBuilding(DeleteBuildingRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_DELETEBUILDINGBYID, request, result.getClass());
        return result;
    }



    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(GetBuildingFloorByBuildingIdRequest request){


        DataResult<List<BuildingFloorPo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBYBUILDINGID, request, result.getClass());
        return ConvertUtils.BuildingFloorPosToBuildingFloorInfoViews(result) ;
    }

    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody AddBuildingFloorRequest request){
        DataResult<Boolean> result = new DataResult<>();
        if(request.getModel().getFloorID()>0){
            result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_UPDATEBUILDINGFLOOR, request, result.getClass());
        }
        else{
            result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_ADDBUILDINGFLOOR, request, result.getClass());
        }

        return result;
    }

    public DataResult<BuildingFloorPo> queryBuildingFloorDetail(GetBuildingFloorByFloorIdRequest request){

        DataResult<BuildingFloorPo> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBYFLOORID, request, result.getClass());
        return ConvertUtils.BuildingFloorPoToBuildingFloorDetailView(result);
    }

    public DataResult<Boolean> batchEditBuildingFloorDetail(BatchAddOrUpdateBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_BATCHADDORUPDATEBUILDINGFLOOR, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteBuildingFloor(DeleteBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_DELETEBUILDINGFLOOR, request, result.getClass());
        return result;
    }

    public PagingResult<RoomInfoView> queryRoomInfoList(SearchHouseRequest request){
        DataResult<PageInfo<HousePo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_SEARCHHOUSE, request, result.getClass());
        return ConvertUtils.HousePosToRoomInfoViews(result) ;
    }

    public DataResult<RoomDetailView> queryRoomDetail(GetHouseByIdRequest request){

        DataResult<HousePo> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_SEARCHHOUSE, request, result.getClass());
        return ConvertUtils.HousePoToRoomDetailView(result);
    }

    public DataResult<Boolean> editRoomDetail(RoomDetailView view){
        DataResult<Boolean> result = new DataResult<>();
        if(view.getRoomSingle()){
            HousePo housePo=new HousePo();
            housePo.setFloor(view.getFloor());
            housePo.setRoomNumber(view.getRoomNumber());
            housePo.setBalconyNumber(view.getBalconyNumber());
            housePo.setHallNumber(view.getHallNumber());
            housePo.setToiletNumber(view.getToiletNumber());
            housePo.setActualArea(view.getActualArea());
            housePo.setBuildingArea(view.getBuildingArea());
            housePo.setBuildingID(view.getBuildingID());
            housePo.setHouseRightName(view.getHouseRightName());
            housePo.setRoomNo(view.getRoomNo());
            housePo.setFloor(view.getFloor());
            housePo.setIsNewHouse(view.getIsNewHouse());
            housePo.setIsDuplexHouse(view.getIsDuplexHouse());
            housePo.setIsLock(view.getIsLock());
            housePo.setIsSpecialRoomNo(view.getIsSpecialRoomNo());


            if(view.getRoomCode()>0){
                AddHouseRequest addHouseRequest=new AddHouseRequest();
                addHouseRequest.setModel(housePo);
                result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_ADDHOUSE, addHouseRequest, result.getClass());
            }
            else{
                EditHouseRequest editHouseRequest=new EditHouseRequest();
                editHouseRequest.setModel(housePo);
                result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_EDITHOUSE, editHouseRequest, result.getClass());
            }
        }
        else{
            BatchGenerateHouseRequest batchGenerateHouseRequest=new BatchGenerateHouseRequest();
            GenerateHousePo generateHousePo=new GenerateHousePo();
            generateHousePo.setFloor(view.getFloor());
            generateHousePo.setRoomNumber(view.getRoomNumber());
            generateHousePo.setBalconyNumber(view.getBalconyNumber());
            generateHousePo.setHallNumber(view.getHallNumber());
            generateHousePo.setToiletNumber(view.getToiletNumber());
            generateHousePo.setActualArea(view.getActualArea());
            generateHousePo.setBuildingArea(view.getBuildingArea());
            generateHousePo.setBuildingID(view.getBuildingID());
            generateHousePo.setFloor(view.getFloor());
            generateHousePo.setIsNewHouse(view.getIsNewHouse());
            generateHousePo.setIsLock(view.getIsLock());
            batchGenerateHouseRequest.setModel(generateHousePo);
            result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_BATCHGENERATEHOUSE, batchGenerateHouseRequest, result.getClass());
        }



        return result;
    }



    public DataResult<Boolean> deleteRoom(DeleteHouseRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_DELETEHOUSE, request, result.getClass());
        return result;
    }



    public PagingResult<RoomGroupByFloorView> queryRoomGroupByFloorList(QueryRoomGroupByFloorListRequest request){

        SearchHouseRequest searchHouseRequest=new SearchHouseRequest();
        searchHouseRequest.setBuildingID(request.getBuildingID());
        searchHouseRequest.setPageIndex(request.getPageIndex());
        searchHouseRequest.setPageSize(request.getPageSize());

        List<RoomGroupByFloorView> roomGroupByFloorViews=new ArrayList<>();

        PagingResult<RoomInfoView> result= queryRoomInfoList(searchHouseRequest);
        if(result.getResultNo()==0){
            List<RoomInfoView> roomInfoViews= result.getData();
            Map<Integer, List<RoomInfoView>> stringListMap= roomInfoViews.stream().collect(Collectors.groupingBy(RoomInfoView::getFloor));
            stringListMap.forEach((Integer key, List<RoomInfoView> values) ->
            {
                RoomGroupByFloorView roomGroupByFloorView=new RoomGroupByFloorView();
                roomGroupByFloorView.setFloor(key.toString());
                roomGroupByFloorView.setBuildingID(request.getBuildingID());
                int i=0;
                for (RoomInfoView value : values){
                    i++;
                    value.setColumn(i);
                }
                roomGroupByFloorView.setRooms(values);
                roomGroupByFloorViews.add(roomGroupByFloorView);
            });
            return PagingResult.Success(roomGroupByFloorViews);
        }
        else {
            return PagingResult.Fail(result);
        }

    }

    public DataResult<Boolean> bindHouseModelImage(BindHouseModelImageRequest request){
        DataResult<Boolean> result = new DataResult<>();
        if(request.getState()==1){

        }
        else{
            CancelHouseTypeImgLinkRequest cancelHouseTypeImgLinkRequest=new CancelHouseTypeImgLinkRequest();
            cancelHouseTypeImgLinkRequest.setHouseIds(request.getRoomCodes());
            result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_CANCELHOUSETYPEIMGLINK, cancelHouseTypeImgLinkRequest, result.getClass());
        }

        return result;
    }

    public DataResult<Boolean> batchEditRoomDetail(BatchUpdateHouseRequest request){

        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_BATCHUPDATEHOUSE, request, result.getClass());
        return result;
    }
}
