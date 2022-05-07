package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.DeleteBuildingRequest;
import com.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.hdc.entity.dto.request.building.SearchBuildingRequest;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.hdc.entity.dto.request.estateFrame.BatchEditRoomRequest;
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
import java.util.HashMap;
import java.util.List;


@Service
public class EstateFrameService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

/*    public PagingResult<EstateFrameInfoView> queryEstateFrameInfos(QueryEstateFrameInfoListRequest request){
        List<EstateFrameInfoView> estateFrameInfoViews = new ArrayList<>();
        estateFrameInfoViews.add(new EstateFrameInfoView(1,"楼盘1"+num));
        estateFrameInfoViews.add(new EstateFrameInfoView(2,"楼盘2"+num));
        estateFrameInfoViews.add(new EstateFrameInfoView(3,"楼盘3"+num));
        estateFrameInfoViews.add(new EstateFrameInfoView(4,"楼盘4"+num));
        estateFrameInfoViews.add(new EstateFrameInfoView(5,"楼盘5"+num));
        if (true) {
            PagingResult<EstateFrameInfoView> pagingResult = new PagingResult<>();
            pagingResult.setData(estateFrameInfoViews);
            if(num==1){
                pagingResult.setTotalCount(10);
            }
            if(num==2){
                pagingResult.setTotalCount(10);
            }
            if(num==3){
                pagingResult.setTotalCount(10);
            }
            if(num==4){
                pagingResult.setTotalCount(10);
            }
            if(num==5){
                pagingResult.setTotalCount(10);
            }
            if(num==6){
                pagingResult.setTotalCount(20);
            }
            if(num==7){
                pagingResult.setTotalCount(20);
            }
            if(num==8){
                pagingResult.setTotalCount(20);
            }
            if(num==9){
                pagingResult.setTotalCount(20);
            }
            if(num==10){
                pagingResult.setTotalCount(20);
            }
            num=num+1;
            if(num>10){
                num=1;
            }
            return pagingResult;
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<EstateFrameInfoView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }*/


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
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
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
        List<RoomGroupByFloorView> views = new ArrayList<>();
        List<RoomGroupByFloorView.RoomView> roomViews=new ArrayList<>();
        roomViews.add(new RoomGroupByFloorView.RoomView("101","76",1));
        roomViews.add(new RoomGroupByFloorView.RoomView("102","71",2));
        views.add(new RoomGroupByFloorView("1层",roomViews));
        roomViews=new ArrayList<>();
        roomViews.add(new RoomGroupByFloorView.RoomView("201","86",1));
        views.add(new RoomGroupByFloorView("2层",roomViews));
        PagingResult<RoomGroupByFloorView> pagingResult = new PagingResult<>();
        pagingResult.setData(views);
        if(true){
            return pagingResult;
        }

        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<RoomGroupByFloorView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> bindHouseModelImage(BindHouseModelImageRequest request){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> batchEditRoomDetail(BatchEditRoomRequest request){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }
}
