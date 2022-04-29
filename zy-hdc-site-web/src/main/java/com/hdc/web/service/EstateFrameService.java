package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.hdc.entity.dto.request.building.SearchBuildingRequest;
import com.hdc.entity.dto.request.buildingFloor.GetBuildingFloorByBuildingIdRequest;
import com.hdc.entity.dto.request.community.QueryEstateFrameInfoListRequest;
import com.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.hdc.entity.dto.request.estateFrame.*;
import com.hdc.entity.dto.request.house.SearchHouseRequest;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.estate.EstatePo;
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

import static com.hdc.entity.constants.HdcServiceUrls.URL_BUILDING_GETBUILDINGBYID;

@Service
public class EstateFrameService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    public PagingResult<EstateFrameInfoView> queryEstateFrameInfos(QueryEstateFrameInfoListRequest request){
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
    }


    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(GetEstateByIdRequest request){

        DataResult<EstatePo> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEBYID, request, result.getClass());
        return ConvertUtils.EstatePoToEstateFrameDetailView(result) ;
    }

    public DataResult<Boolean> editEstateFrameDetail(@RequestBody EstateFrameDetailView estateFrameDetailView){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    static int num=1;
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
/*        if (true) {
            return DataResult.Success(new EstateFrameBuildingDetailView("大盘名","1","1"));
        }*/

        DataResult<BuildingPo> result = new DataResult<>();
        result = restTemplateUtils.post(URL_BUILDING_GETBUILDINGBYID, request, result.getClass());
        DataResult<EstateFrameBuildingDetailView> estateFrameBuildingDetailViewDataResult= ConvertUtils.BuildingPoToEstateFrameBuildingDetailView(result) ;

        if(estateFrameBuildingDetailViewDataResult.getResultNo()==0){
            if(estateFrameBuildingDetailViewDataResult.getResult()!=null){
                GetEstateByIdRequest getEstateByIdRequest=new GetEstateByIdRequest();
                getEstateByIdRequest.setEstateId(estateFrameBuildingDetailViewDataResult.getResult().getEstateID());
                DataResult<EstateFrameDetailView> estateFrameDetailViewDataResult= queryEstateFrameDetail(getEstateByIdRequest);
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

    public DataResult<Boolean> deleteEstateFrameBuilding(DelEstateFrameBuildingRequest request){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }



    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(GetBuildingFloorByBuildingIdRequest request){


        DataResult<List<BuildingFloorPo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBUILDINGID, request, result.getClass());
        return ConvertUtils.BuildingFloorPosToBuildingFloorInfoViews(result) ;
    }

    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody BuildingFloorDetailView view){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<BuildingFloorDetailView> queryBuildingFloorDetail(Integer floorID){
        if (true) {
            return DataResult.Success(new BuildingFloorDetailView("1"));
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<BuildingFloorDetailView> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> batchEditBuildingFloorDetail(BatchEditBuildingFloorDetailRequest view){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteBuildingFloor(DelBuildingFloorRequest request){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public PagingResult<RoomInfoView> queryRoomInfoList(SearchHouseRequest request){
        /*List<RoomInfoView> views = new ArrayList<>();
        views.add(new RoomInfoView("大盘1"+num));
        views.add(new RoomInfoView("大盘2"+num));
        views.add(new RoomInfoView("大盘3"+num));
        views.add(new RoomInfoView("大盘4"+num));
        if (true) {
            PagingResult<RoomInfoView> pagingResult = new PagingResult<>();
            pagingResult.setData(views);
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
        }*/

        DataResult<PageInfo<HousePo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_SEARCHHOUSE, request, result.getClass());
        return ConvertUtils.HousePosToRoomInfoViews(result) ;
    }

    public DataResult<RoomDetailView> queryRoomDetail(String roomCode){
        if (true) {
            return DataResult.Success(new RoomDetailView("1",1));
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<RoomDetailView> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> editRoomDetail(RoomDetailView view){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public PagingResult<CarportInfoView> queryCarportInfoList(SearchHouseRequest request){
        /*List<CarportInfoView> views = new ArrayList<>();
        views.add(new CarportInfoView("大盘1"+num));
        views.add(new CarportInfoView("大盘2"+num));
        views.add(new CarportInfoView("大盘3"+num));
        views.add(new CarportInfoView("大盘4"+num));
        if (true) {
            PagingResult<CarportInfoView> pagingResult = new PagingResult<>();
            pagingResult.setData(views);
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
        }*/

        PagingResult<RoomInfoView> result=queryRoomInfoList(request);
        return  ConvertUtils.RoomInfoViewsToCarportInfoViews(result) ;
    }

    public DataResult<CarportDetailView> queryCarportDetail(String carportCode){
        if (true) {
            return DataResult.Success(new CarportDetailView("1",1));
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<CarportDetailView> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> editCarportDetail(CarportDetailView view){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteRoom(DelRoomRequest request){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteCarport(DelCarportRequest request){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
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
