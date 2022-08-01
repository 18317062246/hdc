package com.hdc.web.service;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.dubbo.impl.estate.IHouseDubboService;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.building.*;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.estate.*;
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
public class EstateFrameService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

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

    public PagingResult<CommunityInfoView> queryCommunityInfos(SearchEstateRequest queryCommunityInfoListRequest){
        queryCommunityInfoListRequest.setCityId(ConvertUtils.CheckIntNull(queryCommunityInfoListRequest.getCityId()));
        queryCommunityInfoListRequest.setZoneID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getZoneID()));
        queryCommunityInfoListRequest.setDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getDistrictID()));
        queryCommunityInfoListRequest.setEstateName(ConvertUtils.CheckString(queryCommunityInfoListRequest.getEstateName()));
        queryCommunityInfoListRequest.setGscopeID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getGscopeID()));
        queryCommunityInfoListRequest.setParentEstateID(ConvertUtils.CheckIntNull(queryCommunityInfoListRequest.getParentEstateID()));

        queryCommunityInfoListRequest.setOfficeDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getOfficeDistrictID()));
        queryCommunityInfoListRequest.setOfficeZoneID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getOfficeZoneID()));
        queryCommunityInfoListRequest.setShopDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getShopDistrictID()));
        queryCommunityInfoListRequest.setShopZoneID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getShopZoneID()));
        DataResult<PageInfo<EstatePo>> result =new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_SEARCHESTATE, queryCommunityInfoListRequest, result.getClass());
        result = estateDubboService.searchEstate(queryCommunityInfoListRequest);
        return ConvertUtils.EstatePosToCommunityInfoViews(result) ;
    }


    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView view){
        view.setCityID(ConvertUtils.CheckInt(view.getCityID()));
        view.setZoneID(ConvertUtils.CheckInt(view.getZoneID()));
        view.setDistrictID(ConvertUtils.CheckInt(view.getDistrictID()));
        view.setEstateName(ConvertUtils.CheckString(view.getEstateName()));
        view.setGscopeID(ConvertUtils.CheckInt(view.getGscopeID()));
        view.setWebDistrictID(ConvertUtils.CheckInt(view.getWebDistrictID()));

        view.setOfficeDistrictID(ConvertUtils.CheckInt(view.getOfficeDistrictID()));
        view.setOfficeZoneID(ConvertUtils.CheckInt(view.getOfficeZoneID()));
        view.setShopDistrictID(ConvertUtils.CheckInt(view.getShopDistrictID()));
        view.setShopZoneID(ConvertUtils.CheckInt(view.getShopZoneID()));

        DataResult<Boolean> result = new DataResult<>();
        DataResult<List<EnumItemPo>> puEnumItemPosDataResult= dictionaryService.queryPropertyUsageEnumItemPos(view.getPropertyUsages());

        SearchEnumItemRequest searchEnumItemRequest=new SearchEnumItemRequest();
        searchEnumItemRequest.setIsShow(true);
        searchEnumItemRequest.setEnumName("PortConfiguration");
        PagingResult<EnumItemPo> pcEnumItemPosDataResult= dictionaryService.queryEnumItemPosNew(searchEnumItemRequest);

        SearchEnumItemRequest searchEnumItemRequest2=new SearchEnumItemRequest();
        searchEnumItemRequest2.setIsShow(true);
        searchEnumItemRequest2.setEnumName("PeerCompanyEstate");
        PagingResult<EnumItemPo> pcEnumItemPosDataResult2= dictionaryService.queryEnumItemPosNew(searchEnumItemRequest2);
        if(puEnumItemPosDataResult.getResultNo()==0&&pcEnumItemPosDataResult.getResultNo()==0&&pcEnumItemPosDataResult2.getResultNo()==0){
            EstatePo estatePo=new EstatePo();
            if(view.getEstateID()!=null&& view.getEstateID()>0){
                DataResult<EstatePo> estatePoDataResult = new DataResult<>();
                GetEstateByIdRequest getEstateByIdRequest=new GetEstateByIdRequest();
                getEstateByIdRequest.setEstateId(view.getEstateID());
                estatePoDataResult=estateDubboService.getEstateById(getEstateByIdRequest);
                if(estatePoDataResult.getResultNo()==0){
                    estatePo=estatePoDataResult.getResult();
                }
                else{
                    return DataResult.Fail(estatePoDataResult.getResultNo(),estatePoDataResult.getMessage(),false);
                }
            }
            estatePo.setEstateID(view.getEstateID());
            estatePo.setEstateAlias(view.getEstateAlias());
            estatePo.setEstateName(view.getEstateName());
            estatePo.setPropertyUsages(puEnumItemPosDataResult.getResult());
            estatePo.setCompletedYear(view.getCompleteYear());
            estatePo.setDetailAddress(view.getDetailAddress());
            estatePo.setLandNumber(view.getLandNumber());
            estatePo.setDistrictID(view.getDistrictID());
            estatePo.setZoneID(view.getZoneID());
            estatePo.setGscopeID(view.getGscopeID());
            estatePo.setCityID(view.getCityID());
            estatePo.setBusinessDistrictID(view.getWebDistrictID());
            estatePo.setParentEstateID(view.getParentEstateID());
            estatePo.setIsBigEstate(view.getIsBigEstate());

            estatePo.setShopDistrictID(view.getShopDistrictID());
            estatePo.setShopZoneID(view.getShopZoneID());
            estatePo.setOfficeDistrictID(view.getOfficeDistrictID());
            estatePo.setOfficeZoneID(view.getOfficeZoneID());

            estatePo.setCompletedYear(view.getCompleteYear());
            estatePo.setCertName(view.getCertName());
            estatePo.setEstateWebName(view.getWebEstateName());
            estatePo.setAvgPrice(view.getAvgPrice());
            estatePo.setRoomNoRule(view.getRoomNoRule());
            estatePo.setIsLock(ConvertUtils.StringToBool(view.getCbx1()));
            estatePo.setIsHouseTypeImgLock(ConvertUtils.StringToBool(view.getCbx2()));
            estatePo.setIsEstateImgLock(ConvertUtils.StringToBool(view.getCbx3()));
            estatePo.setIsOnlyRent(ConvertUtils.StringToBool(view.getCbx4()));
            estatePo.setShowInWeb(ConvertUtils.StringToBool(view.getCbx5()));
            estatePo.setNoPublic(ConvertUtils.StringToBool(view.getCbx6()));
            estatePo.setEstatePeerCompanyEstates(ConvertUtils.toEstatePeerCompanyEstatePos(pcEnumItemPosDataResult.getData(),pcEnumItemPosDataResult2.getData(), view.getSinaName(),view.getSofangName(),view.getAnjukeName(),view.getEstateExpert()));
            estatePo.setEstateBusinessType(0);
            estatePo.setDetailAddress(view.getDetailAddress());
            estatePo.setSubEstateIds(view.getSubEstateIds());
            estatePo.setOperationSource("EstateFrame");
            estatePo.setFloorHeightType(view.getFloorHeightType());
            if(view.getEstateID()!=null&& view.getEstateID()>0){
                EditEstateRequest request =new EditEstateRequest();
                request.setModel(estatePo);
                result= estateDubboService.editEstate(request);
                //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_EDITESTATE, request, result.getClass());
            }
            else {
                AddEstateRequest request =new AddEstateRequest();
                request.setModel(estatePo);
                result=estateDubboService.addEstate(request);
                //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDESTATE, request, result.getClass());

            }
        }
        else
        {
            result=DataResult.Fail(puEnumItemPosDataResult.getResultNo(),puEnumItemPosDataResult.getMessage());
        }
        return result;
    }

    public DataResult<Boolean> deleteCommunity(DeleteEstateRequest request){

        DataResult<Boolean> result = new DataResult<Boolean>();
        request.setOperationSource("EstateFrame");
        result=estateDubboService.deleteEstate(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_DELETEESTATE, request, result.getClass());
        return result;
    }

    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(GetEstateByIdRequest request){

        DataResult<EstatePo> result = new DataResult<>();

        result=estateDubboService.getEstateById(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEBYID, request, result.getClass());
        DataResult<EstateFrameDetailView> viewDataResult= ConvertUtils.EstatePoToCommunityDetailView(result) ;
        if(viewDataResult.getResultNo()==0&&viewDataResult.getResult().getParentEstateID()!=null&&viewDataResult.getResult().getParentEstateID()!=0){
            request.setEstateId(viewDataResult.getResult().getParentEstateID());
            DataResult<EstatePo> result2 = new DataResult<>();
            result2=estateDubboService.getEstateById(request);
            //result2 = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEBYID, request, result2.getClass());
            DataResult<EstateFrameDetailView> viewDataResult2= ConvertUtils.EstatePoToCommunityDetailView(result2) ;
            if(viewDataResult2.getResultNo()==0){
                viewDataResult.getResult().setCommunityName(viewDataResult2.getResult().getEstateName());
            }
            else{
                viewDataResult.getResult().setCommunityName("error");
            }
        }
        return viewDataResult;
    }

    public DataResult<Boolean> transferEstate(TransferEstateRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= estateDubboService.transferEstate(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_TRANSFERESTATE, request, result.getClass());
        return result;
    }

    public DataResult<Boolean>  importEstate(ImportEstateReguest request){
        DataResult<Boolean> result = new DataResult<>();
        CheckImportEstateReguest checkImportEstateReguest=new CheckImportEstateReguest();
        checkImportEstateReguest.setEstatePos(request==null?null:request.getEstatePos());
        result=estateDubboService.checkImportEstate(checkImportEstateReguest);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_CHECKIMPORTESTATE, request, result.getClass());
        if(result.getResultNo()==0){
            DataResult<ImportEstateResult> importEstateResultDataResult=new DataResult<>();
            if(importEstateResultDataResult.getResultNo()!=null&&
                    importEstateResultDataResult.getResultNo()==0&&
                    importEstateResultDataResult.getResult()!=null&&
                    importEstateResultDataResult.getResult().getOperateResult()!=null&&
                    importEstateResultDataResult.getResult().getOperateResult().getResult()){
                result=DataResult.Success(true);
            }
            else {
                result=DataResult.Fail(-1,"",false);
            }
            importEstateResultDataResult= estateDubboService.importEstate(request);
            //result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_IMPORTESTATE, request, result.getClass());
        }
        return result ;
    }

    /*
    public DataResult<Boolean> batchSetLockBuilding(BatchSetLockBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingDubboService.batchSetLockBuilding(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_BATCHSETLOCKBUILDING, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> batchGenerateBuilding(BatchGenerateBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_BATCHGENERATEBUILDING, request, result.getClass());
        result= buildingDubboService.batchGenerateBuilding(request);
        return result;
    }

    public DataResult<Boolean> batchTransferBuilding( BatchTransferBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_BATCHTANSFERBUILDING, request, result.getClass());
        result= buildingDubboService.batchTransferBuilding(request);
        return result;
    }

    public PagingResult<EstateFrameBuildingInfoView> queryEstateFrameBuildingInfoList(SearchBuildingRequest request){
        if(request!=null&&request.getPageSize()==0){
            return PagingResult.Success(new ArrayList<>());
        }
        DataResult<PageInfo<BuildingPo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_SEARCHBUILDING, request, result.getClass());
        result= buildingDubboService.searchBuilding(request);
        return ConvertUtils.BuildingPosToEstateFrameBuildingInfoViews(result) ;
    }

    public DataResult<Boolean> editEstateFrameBuildingDetail(List<EstateFrameBuildingDetailView> views) {
        DataResult<Boolean> result = new DataResult<>();
        BatchAddBuildingRequest batchAddBuildingRequest = new BatchAddBuildingRequest();
        List<BuildingPo> buildings = new ArrayList<>();
        Boolean isEdit = false;
        for (EstateFrameBuildingDetailView view : views) {
            if (view.getBuildingID() != null && view.getBuildingID() > 0) {
                isEdit = true;
                EditBuildingRequest editBuildingRequest = new EditBuildingRequest();
                BuildingPo buildingPo = new BuildingPo();

                DataResult<BuildingPo> buildingPoDataResult = new DataResult<>();
                GetBuildingByIdRequest getBuildingByIdRequest=new GetBuildingByIdRequest();
                getBuildingByIdRequest.setBuildingId(view.getBuildingID());
                buildingPoDataResult = buildingDubboService.getBuildingById(getBuildingByIdRequest);
                if(buildingPoDataResult.getResultNo()==0){
                    buildingPo=buildingPoDataResult.getResult();

                }
                else{
                    return DataResult.Fail(buildingPoDataResult.getResultNo(),buildingPoDataResult.getMessage(),false);
                }


                buildingPo.setBuildingName(view.getBuildingName());
                buildingPo.setCertName(view.getCertName());
                buildingPo.setStartFloor(view.getStartFloor());
                buildingPo.setTotalFloors(view.getTotalFloors());
                buildingPo.setCompleteYear(view.getCompleteYear());
                buildingPo.setRoomNoRule(view.getRoomNoRule());
                buildingPo.setDenyAdd(ConvertUtils.StringToBool(view.getCbxDenyAdd()));
                buildingPo.setDenyDelete(ConvertUtils.StringToBool(view.getCbxDenyDelete()));
                buildingPo.setBuildingID(view.getBuildingID());
                buildingPo.setEstateID(view.getEstateID());
                buildingPo.setStairType(view.getStairType());
                buildingPo.setBuildingType(view.getBuildingType()==null?null:Integer.parseInt(view.getBuildingType()));
                BuildingUplinkInfoPo buildingUplinkInfoPo = new BuildingUplinkInfoPo();
                buildingUplinkInfoPo.setAddress(view.getAddress());
                buildingPo.setUplinkInfo(buildingUplinkInfoPo);
                buildingPo.setElevatorNumber(view.getElevatorNumber());
                buildingPo.setElevatorRoomNumber(view.getElevatorRoomNumber());
                buildingPo.setBuildingType(view.getBuildingType()==null?null:Integer.parseInt(view.getBuildingType()));
                editBuildingRequest.setModel(buildingPo);
                //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_EDITBUILDING, editBuildingRequest, result.getClass());
                result = buildingDubboService.editBuilding(editBuildingRequest);
            } else {

                SearchEnumItemRequest searchEnumItemRequest =new SearchEnumItemRequest();
                searchEnumItemRequest.setEnumName("BuildingType");
                PagingResult<EnumItemPo> puEnumItemPosDataResult= dictionaryService.queryEnumItemPosNew(searchEnumItemRequest);
                if(puEnumItemPosDataResult.getResultNo()==0){
                    BuildingPo buildingPo = new BuildingPo();
                    buildingPo.setBuildingName(view.getBuildingType()!=null&& Objects.equals(view.getBuildingType(), "车位") ?view.getBuildingCarportName(): view.getBuildingName());
                    buildingPo.setCertName(view.getCertName());
                    buildingPo.setStartFloor(view.getStartFloor());
                    buildingPo.setTotalFloors(view.getTotalFloors());
                    buildingPo.setCompleteYear(view.getCompleteYear());
                    buildingPo.setRoomNoRule(view.getRoomNoRule());
                    buildingPo.setBuildingID(view.getBuildingID());
                    buildingPo.setEstateID(view.getEstateID());
                    buildingPo.setCertName(view.getCertName());
                    buildingPo.setCompleteYear(view.getCompleteYear());
                    buildingPo.setElevatorNumber(view.getElevatorNumber());
                    buildingPo.setElevatorRoomNumber(view.getElevatorRoomNumber());
                    buildingPo.setEstateBusinessType(view.getEstateBusinessType());
                    BuildingUplinkInfoPo buildingUplinkInfoPo = new BuildingUplinkInfoPo();
                    buildingUplinkInfoPo.setAddress(view.getAddress());
                    buildingPo.setUplinkInfo(buildingUplinkInfoPo);
                    buildingPo.setStairType(view.getSelectStairType());
                    EnumItemPo puEnumItemPoDataResult= puEnumItemPosDataResult.getData().stream().filter(t-> Objects.equals(t.getItemName(), view.getBuildingType())).findFirst().orElse(null);
                    if(puEnumItemPoDataResult!=null){
                        buildingPo.setBuildingType(puEnumItemPoDataResult.getItemID());
                    }
                    buildings.add(buildingPo);
                }
            }
        }

        if (isEdit == false) {
            batchAddBuildingRequest.setBuildings(buildings);
            //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_BATCHADDBUILDING, batchAddBuildingRequest, result.getClass());
            result =buildingDubboService.batchAddBuilding(batchAddBuildingRequest);
        }


        return result;
    }

    public DataResult<EstateFrameBuildingDetailView> queryEstateFrameBuildingDetail(GetBuildingByIdRequest request){

        DataResult<BuildingPo> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_GETBUILDINGBYID, request, result.getClass());
        result = buildingDubboService.getBuildingById(request);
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
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_DELETEBUILDINGBYID, request, result.getClass());
        result =buildingDubboService.deleteBuilding(request);
        return result;
    }

    public DataResult<Boolean> batchMergeBuilding(BatchMergeBuildingRequest request){
        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_BATCHMERGEBUILDING, request, result.getClass());
        result= buildingDubboService.batchMergeBuilding(request);
        return result;
    }

    public DataResult<Boolean> updateBuildingCompleteYear( UpdateBuildingCompleteYearRequest request){
        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_UPDATEBUILDINGCOMPLETEYEAR, request, result.getClass());
        result= buildingDubboService.updateBuildingCompleteYear(request);
        return result;
    }


    public PagingResult<BuildingFloorInfoView> queryBuildingFloorInfoList(GetBuildingFloorByBuildingIdRequest request){

        DataResult<List<BuildingFloorPo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBYBUILDINGID, request, result.getClass());
        result= buildingFloorDubboService.getBuildingFloorByBuildingId(request);
        return ConvertUtils.BuildingFloorPosToBuildingFloorInfoViews(result) ;
    }

    public DataResult<Boolean> editBuildingFloorDetail(@RequestBody AddBuildingFloorRequest request){
        DataResult<Boolean> result = new DataResult<>();
        if(request.getModel().getFloorID()!=null&& request.getModel().getFloorID()>0){
            //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_UPDATEBUILDINGFLOOR, request, result.getClass());
            UpdateBuildingFloorRequest updateBuildingFloorRequest=new UpdateBuildingFloorRequest();
            updateBuildingFloorRequest.setModel(request.getModel());
            result= buildingFloorDubboService.updateBuildingFloor(updateBuildingFloorRequest);
        }
        else{
            //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_ADDBUILDINGFLOOR, request, result.getClass());
            result= buildingFloorDubboService.addBuildingFloor(request);
        }

        return result;
    }

    public DataResult<BuildingFloorPo> queryBuildingFloorDetail(GetBuildingFloorByFloorIdRequest request){

        DataResult<BuildingFloorPo> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBYFLOORID, request, result.getClass());
        result= buildingFloorDubboService.getBuildingFloorByFloorId(request);
        return ConvertUtils.BuildingFloorPoToBuildingFloorDetailView(result);
    }

    public DataResult<Boolean> batchEditBuildingFloorDetail(BatchAddOrUpdateBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_BATCHADDORUPDATEBUILDINGFLOOR, request, result.getClass());
        result= buildingFloorDubboService.batchAddOrUpdateBuildingFloor(request);
        return result;
    }

    public DataResult<Boolean> deleteBuildingFloor(DeleteBuildingFloorRequest request){

        DataResult<Boolean> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_DELETEBUILDINGFLOOR, request, result.getClass());
        result= buildingFloorDubboService.deleteBuildingFloor(request);
        return result;
    }

    public DataResult<Boolean> batchGenerateBuildingFloor(BatchGenerateBuildingFloorRequest request){
        DataResult<Boolean> result = new DataResult<>();
        result= buildingFloorDubboService.batchGenerateBuildingFloor(request);
        return result;
    }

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

        SearchHouseRequest searchHouseRequest=new SearchHouseRequest();
        searchHouseRequest.setBuildingID(request.getBuildingID());
        searchHouseRequest.setPageIndex(request.getPageIndex());
        searchHouseRequest.setPageSize(request.getPageSize());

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
    }*/
}
