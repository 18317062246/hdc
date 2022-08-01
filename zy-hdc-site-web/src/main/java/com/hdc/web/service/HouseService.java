package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.dubbo.impl.estate.IHouseDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.*;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.estate.CheckImportEstateReguest;
import com.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.hdc.entity.dto.request.estate.GetHouseTypeImgReguest;
import com.hdc.entity.dto.request.estate.TransferEstateRequest;
import com.hdc.entity.dto.request.estateFrame.BindHouseTypeImageRequest;
import com.hdc.entity.dto.request.estateFrame.QueryHouseTypeImageListRequest;
import com.hdc.entity.dto.request.estateFrame.QueryRoomGroupByFloorListRequest;
import com.hdc.entity.dto.request.file.ImportEstateReguest;
import com.hdc.entity.dto.request.house.*;
import com.hdc.entity.dto.response.clean.ImportEstateResult;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.building.BuildingUplinkInfoPo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.house.*;
import com.hdc.entity.vo.*;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


@Service
public class HouseService {



    @Autowired
    private DictionaryService dictionaryService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

    @DubboReference(interfaceClass = IBuildingDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingDubboService buildingDubboService;

    @DubboReference(interfaceClass = IBuildingFloorDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingFloorDubboService buildingFloorDubboService;

    @DubboReference(interfaceClass = IHouseDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IHouseDubboService houseDubboService;



    public  DataResult<Boolean> batchTransferHouse(BatchTransferHouseRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_BATCHTRANSFERHOUSE, request, result.getClass());
        result= houseDubboService.batchTransferHouse(request);
        return result;
    }

    public PagingResult<RoomInfoView> queryRoomInfoList(SearchHouseRequest request){
        DataResult<PageInfo<HousePo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_SEARCHHOUSE, request, result.getClass());
        result= houseDubboService.searchHouse(request);
        return ConvertUtils.HousePosToRoomInfoViews(result) ;
    }

    public PagingResult<RoomInfoView> queryRoomInfoList(SearchHouseListRequest request){
        DataResult<List<HousePo>> result = new DataResult<>();
        result= houseDubboService.searchHouseList(request);
        return ConvertUtils.HousePoListToRoomInfoViews(result) ;
    }

    public DataResult<RoomDetailView> queryRoomDetail(GetHouseByIdRequest request){

        DataResult<HousePo> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_GETHOUSEBYID, request, result.getClass());
        result= houseDubboService.getHouseById(request);
        return ConvertUtils.HousePoToRoomDetailView(result);
    }

    public DataResult<Boolean> batchSetLockHouse(BatchSetLockHouseRequest request){
        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_BATCHSETLOCKHOUSE, request, result.getClass());
        result=houseDubboService.batchSetLockHouse(request);
        return result;
    }

    public DataResult<Boolean> editRoomDetail(RoomDetailView view){
        DataResult<Boolean> result = new DataResult<>();
        if(Objects.equals(view.getRoomSingle(), "roomSingle")){
            HousePo housePo=new HousePo();

            if(view.getHouseId()!=null&& view.getHouseId()>0){
                DataResult<HousePo> housePoDataResult = new DataResult<>();
                GetHouseByIdRequest getHouseByIdRequest=new GetHouseByIdRequest();
                getHouseByIdRequest.setHouseId(view.getHouseId());
                housePoDataResult= houseDubboService.getHouseById(getHouseByIdRequest);
                if(housePoDataResult.getResultNo()==0){
                    housePo=housePoDataResult.getResult();
                }
                else{
                    return DataResult.Fail(housePoDataResult.getResultNo(),housePoDataResult.getMessage(),false);
                }
            }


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
            housePo.setIsNewHouse(ConvertUtils.StringToBool(view.getIsNewHouse()));
            housePo.setIsDuplexHouse(ConvertUtils.StringToBool(view.getIsDuplexHouse()));
            housePo.setIsLock(ConvertUtils.StringToBool(view.getIsLock()));
            housePo.setIsSpecialRoomNo(ConvertUtils.StringToBool(view.getIsSpecialRoomNo()));
            housePo.setHouseID(view.getHouseId());
            housePo.setDirection(view.getDirection());

            if(view.getHouseId()!=null&& view.getHouseId()>0){
                EditHouseRequest addHouseRequest=new EditHouseRequest();
                addHouseRequest.setModel(housePo);
                //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_EDITHOUSE, addHouseRequest, result.getClass());
                result= houseDubboService.editHouse(addHouseRequest);
            }
            else{
                AddHouseRequest editHouseRequest=new AddHouseRequest();
                editHouseRequest.setModel(housePo);
                //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_ADDHOUSE, editHouseRequest, result.getClass());
                result= houseDubboService.addHouse(editHouseRequest);
            }
        }
        else{
            BatchGenerateHouseRequest batchGenerateHouseRequest=new BatchGenerateHouseRequest();
            GenerateHousePo generateHousePo=new GenerateHousePo();
            generateHousePo.setFloorFrom(view.getFloorFrom());
            generateHousePo.setFloorTo(view.getFloorTo());
            generateHousePo.setFloor(view.getFloor());
            generateHousePo.setRoomNoTo(view.getRoomNoTo());
            generateHousePo.setRoomNoFrom(view.getRoomNoFrom());
            generateHousePo.setRoomNumber(view.getRoomNumber());
            generateHousePo.setBalconyNumber(view.getBalconyNumber());
            generateHousePo.setHallNumber(view.getHallNumber());
            generateHousePo.setToiletNumber(view.getToiletNumber());
            generateHousePo.setActualArea(view.getActualArea());
            generateHousePo.setBuildingArea(view.getBuildingArea());
            generateHousePo.setBuildingID(view.getBuildingID());
            generateHousePo.setIsNewHouse(ConvertUtils.StringToBool( view.getIsNewHouse()));
            generateHousePo.setIsLock(ConvertUtils.StringToBool(view.getIsLock()));
            generateHousePo.setNamePrefix(view.getNamePrefix());
            generateHousePo.setDirection(view.getDirection());
            batchGenerateHouseRequest.setModel(generateHousePo);


            //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_BATCHGENERATEHOUSE, batchGenerateHouseRequest, result.getClass());
            result= houseDubboService.batchGenerateHouse(batchGenerateHouseRequest);
        }
        return result;
    }



    public DataResult<Boolean> deleteRoom(DeleteHouseRequest request){

        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_DELETEHOUSE, request, result.getClass());
        result= houseDubboService.deleteHouse(request);
        return result;
    }

    public DataResult<List<HousePropertyChiefPo>> housePropertyChief( HousePropertyChiefRequest request){
        DataResult<List<HousePropertyChiefPo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_HOUSEPROPERTYCHIEF, request, result.getClass());
        result= houseDubboService.housePropertyChief(request);
        return result;
    }

    public DataResult<Boolean> mergeHouse(@RequestBody MergeHouseRequest request){
        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_MERGEHOUSE, request, result.getClass());
        result= houseDubboService.mergeHouse(request);
        return result;
    }


    public PagingResult<RoomGroupByFloorView> queryRoomGroupByFloorList(QueryRoomGroupByFloorListRequest request){

/*        SearchHouseRequest searchHouseRequest=new SearchHouseRequest();
        searchHouseRequest.setBuildingID(request.getBuildingID());
        searchHouseRequest.setPageIndex(request.getPageIndex());
        searchHouseRequest.setPageSize(request.getPageSize());*/

        SearchHouseListRequest searchHouseListRequest=new SearchHouseListRequest();
        searchHouseListRequest.setBuildingID(request.getBuildingID());

        List<RoomGroupByFloorView> roomGroupByFloorViews=new ArrayList<>();

        PagingResult<RoomInfoView>  result= queryRoomInfoList(searchHouseListRequest);
        //PagingResult<RoomInfoView> result= queryRoomInfoList(searchHouseRequest);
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

    public DataResult<Boolean> bindHouseTypeImage(BindHouseTypeImageRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        if (request.getState()!=null&& request.getState() == 1) {
            SetHouseTypeImgLinkRequest setHouseTypeImgLinkRequest=new SetHouseTypeImgLinkRequest();
            List<SetHouseTypeImgLinkPo> setHouseTypeImgLinkPos=new ArrayList<>();

            for (Long roomCode :request.getRoomCodes()){
                for (Integer houseTypeImgID  :request.getHouseTypeImgIDs()){
                    SetHouseTypeImgLinkPo setHouseTypeImgLinkPo=new SetHouseTypeImgLinkPo();
                    setHouseTypeImgLinkPo.setHouseID(roomCode);
                    setHouseTypeImgLinkPo.setHouseTypeImgID(houseTypeImgID);
                    setHouseTypeImgLinkPos.add(setHouseTypeImgLinkPo);
                }

            }
            setHouseTypeImgLinkRequest.setHouseTypeImgs(setHouseTypeImgLinkPos);
            //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_SETHOUSETYPEIMGLINK, setHouseTypeImgLinkRequest, result.getClass());
            result= houseDubboService.setHouseTypeImgLink(setHouseTypeImgLinkRequest);
        } else {
            CancelHouseTypeImgLinkRequest cancelHouseTypeImgLinkRequest = new CancelHouseTypeImgLinkRequest();
            cancelHouseTypeImgLinkRequest.setHouseIds(request.getRoomCodes());
            //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_CANCELHOUSETYPEIMGLINK, cancelHouseTypeImgLinkRequest, result.getClass());
            result= houseDubboService.cancelHouseTypeImgLink(cancelHouseTypeImgLinkRequest);
        }

        return result;
    }

    public DataResult<Boolean> batchEditRoomDetail(BatchUpdateHouseRequest request){

        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_BATCHUPDATEHOUSE, request, result.getClass());
        result= houseDubboService.batchUpdateHouse(request);
        return result;
    }

    public PagingResult<HouseTypeImgView> queryHouseTypeImageList(QueryHouseTypeImageListRequest request) {
        GetHouseTypeImgReguest getHouseTypeImgReguest=new GetHouseTypeImgReguest();
        getHouseTypeImgReguest.setEstateId(request.getEstateId());

        DataResult<List<HouseTypeImgPo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETHOUSETYPEIMG, getHouseTypeImgReguest, result.getClass());
        result= estateDubboService.getHouseTypeImg(getHouseTypeImgReguest);
        return ConvertUtils.HouseTypeImgPoPosToHouseTypeImgViews(result, request);
    }

    public  PagingResult<HouseTypeImageGroupView> queryHouseTypeImageGroupList(QueryHouseTypeImageListRequest request){
        PagingResult<HouseTypeImgView> houseTypeImgViewPagingResult= queryHouseTypeImageList(request);
        if(houseTypeImgViewPagingResult.getResultNo()==0){

            List<HouseTypeImageGroupView> houseTypeImageGroupViews=new ArrayList<>();
            Map<String, List<HouseTypeImgView>> stringListMap= houseTypeImgViewPagingResult.getData().stream().collect(Collectors.groupingBy(HouseTypeImgView::getHouseTypeName));
            stringListMap.forEach((String key, List<HouseTypeImgView> values) ->
            {
                HouseTypeImageGroupView houseTypeImageGroupView=new HouseTypeImageGroupView();
                houseTypeImageGroupView.setHouseTypeName(key);
                houseTypeImageGroupViews.add(houseTypeImageGroupView);
            });

            return PagingResult.Success(houseTypeImageGroupViews);
        }
        else{
            return PagingResult.Fail(houseTypeImgViewPagingResult);
        }
    }

    public DataResult<List<EstateHouseTypeImgPo>> getHouseTypeImgById(@RequestBody GetHouseTypeImgByIdRequest request){
        DataResult<List<EstateHouseTypeImgPo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_HOUSE_GETHOUSETYPEIMGBYID, request, result.getClass());
        result= houseDubboService.getHouseTypeImgById(request);
        return result;
    }
}
