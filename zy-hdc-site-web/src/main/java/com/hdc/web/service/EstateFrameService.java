package com.hdc.web.service;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.dubbo.impl.estate.IHouseDubboService;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.constants.StringConstants;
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
import com.hdc.entity.po.estate.EstatePeerCompanyEstatePo;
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

import java.math.BigDecimal;
import java.util.*;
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

    public PagingResult<CommunityInfoView> queryCommunityInfos(SearchEstateRequest queryCommunityInfoListRequest) {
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
        DataResult<PageInfo<EstatePo>> result = new DataResult<>();
        result = estateDubboService.searchEstate(queryCommunityInfoListRequest);
        return ConvertUtils.EstatePosToCommunityInfoViews(result);
    }


    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView view) {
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
        DataResult<List<EnumItemPo>> puEnumItemPosDataResult = dictionaryService.queryPropertyUsageEnumItemPos(view.getPropertyUsages());

        SearchEnumItemRequest searchEnumItemRequest = new SearchEnumItemRequest();
        searchEnumItemRequest.setIsShow(true);
        searchEnumItemRequest.setEnumName(StringConstants.PortConfiguration);
        PagingResult<EnumItemPo> portConfigurationEnumItemPosDataResult = dictionaryService.queryEnumItemPosNew(searchEnumItemRequest);

        SearchEnumItemRequest searchEnumItemRequest2 = new SearchEnumItemRequest();
        searchEnumItemRequest2.setIsShow(true);
        searchEnumItemRequest2.setEnumName(StringConstants.PeerCompanyEstate);
        PagingResult<EnumItemPo> peerCompanyEstateEnumItemPosDataResult = dictionaryService.queryEnumItemPosNew(searchEnumItemRequest2);
        if (puEnumItemPosDataResult.getResultNo() == 0 && portConfigurationEnumItemPosDataResult.getResultNo() == 0 && peerCompanyEstateEnumItemPosDataResult.getResultNo() == 0) {
            EstatePo estatePo = new EstatePo();
            if (view.getEstateID() != null && view.getEstateID() > 0) {
                DataResult<EstatePo> estatePoDataResult = new DataResult<>();
                GetEstateByIdRequest getEstateByIdRequest = new GetEstateByIdRequest();
                getEstateByIdRequest.setEstateId(view.getEstateID());
                estatePoDataResult = estateDubboService.getEstateById(getEstateByIdRequest);
                if (estatePoDataResult.getResultNo() == 0) {
                    estatePo = estatePoDataResult.getResult();
                } else {
                    return DataResult.Fail(estatePoDataResult.getResultNo(), estatePoDataResult.getMessage(), false);
                }
            }
            estatePo.setEstateID(view.getEstateID() == null ? estatePo.getEstateID() : view.getEstateID());
            estatePo.setEstateAlias(view.getEstateAlias() == null ? estatePo.getEstateAlias() : view.getEstateAlias());
            estatePo.setEstateName(view.getEstateName() == null ? estatePo.getEstateName() : view.getEstateName());
            estatePo.setPropertyUsages(puEnumItemPosDataResult.getResult() == null ? estatePo.getPropertyUsages() : puEnumItemPosDataResult.getResult());
            estatePo.setCompletedYear(view.getCompleteYear() == null ? estatePo.getCompletedYear() : view.getCompleteYear());
            estatePo.setDetailAddress(view.getDetailAddress() == null ? estatePo.getDetailAddress() : view.getDetailAddress());
            estatePo.setLandNumber(view.getLandNumber() == null ? estatePo.getLandNumber() : view.getLandNumber());
            estatePo.setDistrictID(view.getDistrictID() == null ? estatePo.getDistrictID() : view.getDistrictID());
            estatePo.setZoneID(view.getZoneID() == null ? estatePo.getZoneID() : view.getZoneID());
            estatePo.setGscopeID(view.getGscopeID() == null ? estatePo.getGscopeID() : view.getGscopeID());
            estatePo.setCityID(view.getCityID() == null ? estatePo.getCityID() : view.getCityID());
            estatePo.setBusinessDistrictID(view.getWebDistrictID() == null ? estatePo.getBusinessDistrictID() : view.getWebDistrictID());

            estatePo.setParentEstateID(view.getParentEstateID() == null ? estatePo.getParentEstateID() : ConvertUtils.SetNull(view.getParentEstateID()));

            estatePo.setIsBigEstate(view.getIsBigEstate() == null ? estatePo.getIsBigEstate() : view.getIsBigEstate());

            estatePo.setShopDistrictID(view.getShopDistrictID() == null ? estatePo.getShopDistrictID() : view.getShopDistrictID());
            estatePo.setShopZoneID(view.getShopZoneID() == null ? estatePo.getShopZoneID() : view.getShopZoneID());
            estatePo.setOfficeDistrictID(view.getOfficeDistrictID() == null ? estatePo.getOfficeDistrictID() : view.getOfficeDistrictID());
            estatePo.setOfficeZoneID(view.getOfficeZoneID() == null ? estatePo.getOfficeZoneID() : view.getOfficeZoneID());

            estatePo.setCompletedYear(view.getCompleteYear() == null ? estatePo.getCompletedYear() : ConvertUtils.SetNull(view.getCompleteYear()));
            estatePo.setCertName(view.getCertName() == null ? estatePo.getCertName() : view.getCertName());
            estatePo.setEstateWebName(view.getWebEstateName() == null ? estatePo.getEstateWebName() : view.getWebEstateName());


            estatePo.setAvgPrice(view.getAvgPrice() == null ? estatePo.getAvgPrice() : ConvertUtils.SetNull(view.getAvgPrice()));

            estatePo.setRoomNoRule(view.getRoomNoRule() == null ? estatePo.getRoomNoRule() : ConvertUtils.SetNull(view.getRoomNoRule()));

            estatePo.setIsLock(view.getCbx1() == null ? estatePo.getIsLock() : ConvertUtils.StringToBool(view.getCbx1()));
            estatePo.setIsHouseTypeImgLock(view.getCbx2() == null ? estatePo.getIsHouseTypeImgLock() : ConvertUtils.StringToBool(view.getCbx2()));
            estatePo.setIsEstateImgLock(view.getCbx3() == null ? estatePo.getIsEstateImgLock() : ConvertUtils.StringToBool(view.getCbx3()));
            estatePo.setIsOnlyRent(view.getCbx4() == null ? estatePo.getIsOnlyRent() : ConvertUtils.StringToBool(view.getCbx4()));
            estatePo.setShowInWeb(view.getCbx5() == null ? estatePo.getShowInWeb() : ConvertUtils.StringToBool(view.getCbx5()));
            //estatePo.setNoPublic(view.getCbx6()==null?estatePo.getNoPublic():ConvertUtils.StringToBool(view.getCbx6()));

            List<EstatePeerCompanyEstatePo> estatePeerCompanyEstatePos = ConvertUtils.toEstatePeerCompanyEstatePos(portConfigurationEnumItemPosDataResult.getData(), peerCompanyEstateEnumItemPosDataResult.getData(), view.getPortConfigurationlist(), view.getEstateExpert());
            estatePo.setEstatePeerCompanyEstates((view.getPortConfigurationlist() == null) ? estatePo.getEstatePeerCompanyEstates() : estatePeerCompanyEstatePos);
            estatePo.setDetailAddress(view.getDetailAddress() == null ? estatePo.getDetailAddress() : view.getDetailAddress());
            estatePo.setSubEstateIds(view.getSubEstateIds() == null ? estatePo.getSubEstateIds() : ConvertUtils.SetNull(view.getSubEstateIds()));
            estatePo.setOperationSource(StringConstants.EstateFrame);
            estatePo.setFloorHeightType(view.getFloorHeightType() == null ? estatePo.getFloorHeightType() : ConvertUtils.SetNull(view.getFloorHeightType()));
            estatePo.setDistrictType(view.getDistrictType() == null ? estatePo.getDistrictType() : view.getDistrictType());

            if (view.getEstateID() != null && view.getEstateID() > 0) {
                EditEstateRequest request = new EditEstateRequest();
                request.setModel(estatePo);
                result = estateDubboService.editEstate(request);
            } else {
                AddEstateRequest request = new AddEstateRequest();
                request.setModel(estatePo);
                result = estateDubboService.addEstate(request);
            }
            if (result.getResultNo() == 0) {
                if (estatePo.getParentEstateID() != null) {
                    GetEstateByIdRequest getEstateByIdRequest = new GetEstateByIdRequest();
                    getEstateByIdRequest.setEstateId(estatePo.getParentEstateID());
                    DataResult<EstatePo> bigEstatePoDataResult = estateDubboService.getEstateById(getEstateByIdRequest);

                    if (bigEstatePoDataResult.getResultNo() == 0 && bigEstatePoDataResult.getResult() != null) {
                        EstatePo bigEstatePo = bigEstatePoDataResult.getResult();
                        String bigEstateDetailAddress = bigEstatePo.getDetailAddress();
                        if (bigEstateDetailAddress == null) {
                            bigEstateDetailAddress = "";
                        }
                        List<String> bigEstateDetailAddressList = Arrays.asList(bigEstateDetailAddress.split(","));
                        String estateDetailAddress = estatePo.getDetailAddress();
                        String d = bigEstateDetailAddressList.stream().filter(t -> Objects.equals(t, estateDetailAddress)).findFirst().orElse(null);
                        if (d == null) {
                            if (Objects.equals(bigEstateDetailAddress, "")) {
                                bigEstateDetailAddress = estateDetailAddress;
                            } else {
                                bigEstateDetailAddress = bigEstateDetailAddress + "," + estateDetailAddress;
                            }
                            bigEstatePo.setDetailAddress(bigEstateDetailAddress);
                            EditEstateRequest request = new EditEstateRequest();
                            request.setModel(bigEstatePo);
                            return estateDubboService.editEstate(request);
                        }
                    }
                }
            }

        } else {
            result = DataResult.Fail(puEnumItemPosDataResult.getResultNo(), puEnumItemPosDataResult.getMessage());
        }
        return result;
    }

    public DataResult<Boolean> deleteCommunity(DeleteEstateRequest request) {

        DataResult<Boolean> result = new DataResult<Boolean>();
        request.setOperationSource(StringConstants.EstateFrame);
        result = estateDubboService.deleteEstate(request);
        return result;
    }

    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(GetEstateByIdRequest request) {

        DataResult<EstatePo> result = new DataResult<>();

        result = estateDubboService.getEstateById(request);
        DataResult<EstateFrameDetailView> viewDataResult = ConvertUtils.EstatePoToCommunityDetailView(result);
        if (viewDataResult.getResultNo() == 0 && viewDataResult.getResult().getParentEstateID() != null && viewDataResult.getResult().getParentEstateID() != 0) {
            request.setEstateId(viewDataResult.getResult().getParentEstateID());
            DataResult<EstatePo> result2 = new DataResult<>();
            result2 = estateDubboService.getEstateById(request);
            DataResult<EstateFrameDetailView> viewDataResult2 = ConvertUtils.EstatePoToCommunityDetailView(result2);
            if (viewDataResult2.getResultNo() == 0) {
                viewDataResult.getResult().setCommunityName(viewDataResult2.getResult().getEstateName());
            } else {
                viewDataResult.getResult().setCommunityName("error");
            }
        }
        return viewDataResult;
    }

    public DataResult<Boolean> transferEstate(TransferEstateRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = estateDubboService.transferEstate(request);
        return result;
    }

    public DataResult<Boolean> importEstate(ImportEstateReguest request) {
        DataResult<Boolean> result = new DataResult<>();
        CheckImportEstateReguest checkImportEstateReguest = new CheckImportEstateReguest();
        checkImportEstateReguest.setEstatePos(request == null ? null : request.getEstatePos());
        result = estateDubboService.checkImportEstate(checkImportEstateReguest);
        if (result.getResultNo() == 0) {
            DataResult<ImportEstateResult> importEstateResultDataResult = estateDubboService.importEstate(request);
            if (
                    importEstateResultDataResult.getResultNo() == 0 &&
                            importEstateResultDataResult.getResult() != null &&
                            importEstateResultDataResult.getResult().getOperateResult() != null &&
                            importEstateResultDataResult.getResult().getOperateResult().getResult()) {
                result = DataResult.Success(true);
            } else {
                result = DataResult.Fail(importEstateResultDataResult.getResultNo(), importEstateResultDataResult.getMessage(), false);
            }
        }
        return result;
    }
}
