package com.hdc.web.service;


import com.github.pagehelper.PageInfo;

import com.hdc.dubbo.impl.baseinfo.ICityDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.estate.*;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.entity.vo.EstateFrameDetailView;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;


@Service
public class BigEstateService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @Autowired
    private DictionaryService dictionaryService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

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
}
