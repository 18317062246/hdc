package com.hdc.web.service;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.community.QueryEstateFrameInfoListRequest;
import com.hdc.entity.dto.request.estateFrame.*;
import com.hdc.entity.vo.*;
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


    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(Integer estateID){
        if (true) {
            return DataResult.Success(new EstateFrameDetailView("大盘名",1,1,"true"));
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<EstateFrameDetailView> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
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
    public PagingResult<EstateFrameBuildingInfoView> queryEstateFrameBuildingInfoList(QueryEstateFrameBuildingInfoListRequest request){
        List<EstateFrameBuildingInfoView> views = new ArrayList<>();
        views.add(new EstateFrameBuildingInfoView(1,"大盘1"+num,1));
        views.add(new EstateFrameBuildingInfoView(2,"大盘2"+num,2));
        views.add(new EstateFrameBuildingInfoView(3,"大盘3"+num,3));
        views.add(new EstateFrameBuildingInfoView(4,"大盘4"+num,4));
        views.add(new EstateFrameBuildingInfoView(5,"大盘5"+num,5));
        if (true) {
            PagingResult<EstateFrameBuildingInfoView> pagingResult = new PagingResult<>();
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
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<EstateFrameBuildingInfoView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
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

    public DataResult<EstateFrameBuildingDetailView> queryEstateFrameBuildingDetail(Integer buildingID){
        if (true) {
            return DataResult.Success(new EstateFrameBuildingDetailView("大盘名","1","1"));
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<EstateFrameBuildingDetailView> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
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



    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(QueryBuildingFloorInfoListRequest request){
        List<BuildingFloorInfoView> views = new ArrayList<>();
        views.add(new BuildingFloorInfoView(1,"1","大盘1"+num));
        views.add(new BuildingFloorInfoView(2,"2","大盘2"+num));
        views.add(new BuildingFloorInfoView(3,"3","大盘3"+num));
        views.add(new BuildingFloorInfoView(4,"4","大盘4"+num));
        views.add(new BuildingFloorInfoView(5,"5","大盘5"+num));
        if (true) {
            PagingResult<BuildingFloorInfoView> pagingResult = new PagingResult<>();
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
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<BuildingFloorInfoView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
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

    public PagingResult<RoomInfoView> queryRoomInfoList(QueryRoomInfoListRequest request){
        List<RoomInfoView> views = new ArrayList<>();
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
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<RoomInfoView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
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

    public PagingResult<CarportInfoView> queryCarportInfoList(QueryCarportInfoListRequest request){
        List<CarportInfoView> views = new ArrayList<>();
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
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<CarportInfoView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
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
