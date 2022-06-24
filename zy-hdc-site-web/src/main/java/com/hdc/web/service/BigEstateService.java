package com.hdc.web.service;


import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.estate.AddEstateRequest;
import com.hdc.entity.dto.request.estate.DeleteEstateRequest;
import com.hdc.entity.dto.request.estate.EditEstateRequest;
import com.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.entity.vo.EstateFrameDetailView;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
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

    public PagingResult<CommunityInfoView> queryCommunityInfos(SearchEstateRequest queryCommunityInfoListRequest){
        queryCommunityInfoListRequest.setCityId(440300);//ConvertUtils.CheckIntNull(queryCommunityInfoListRequest.getCityId()));
        queryCommunityInfoListRequest.setZoneID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getZoneID()));
        queryCommunityInfoListRequest.setDistrictID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getDistrictID()));
        queryCommunityInfoListRequest.setEstateName("测试");//(ConvertUtils.CheckString(queryCommunityInfoListRequest.getEstateName()));
        queryCommunityInfoListRequest.setGscopeID(ConvertUtils.CheckInt(queryCommunityInfoListRequest.getGscopeID()));
        queryCommunityInfoListRequest.setParentEstateID(ConvertUtils.CheckIntNull(queryCommunityInfoListRequest.getParentEstateID()));
        DataResult<PageInfo<EstatePo>> result =new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_SEARCHESTATE, queryCommunityInfoListRequest, result.getClass());

        return ConvertUtils.EstatePosToCommunityInfoViews(result) ;
    }

    public PagingResult<CommunityInfoView>  queryCommunityAllInfos(SearchEstateRequest queryCommunityInfoListRequest){
        Boolean flag=true;
        queryCommunityInfoListRequest.setPageSize(100);
        List<CommunityInfoView> communityInfoViews=new ArrayList<>();
        PagingResult<CommunityInfoView> communityInfoViewPagingResult= queryCommunityInfos(queryCommunityInfoListRequest);
        int i=0;
        if(communityInfoViewPagingResult.getResultNo()==0){
            communityInfoViews.addAll(communityInfoViewPagingResult.getData());
            while (true){
                i++;
                if(i>100000){
                    flag=false;
                    break;
                }
                if(queryCommunityInfoListRequest.getPageIndex()*queryCommunityInfoListRequest.getPageSize()>=communityInfoViewPagingResult.getTotalCount()){
                    break;
                }
                queryCommunityInfoListRequest.setPageIndex(queryCommunityInfoListRequest.getPageIndex()+1);
                communityInfoViewPagingResult= queryCommunityInfos(queryCommunityInfoListRequest);
                if(communityInfoViewPagingResult.getResultNo()!=0){
                    flag=false;
                    break;
                }
                else{
                    communityInfoViews.addAll(communityInfoViewPagingResult.getData());
                }
            }
        }
        else{
            flag=false;
        }
        if(!flag){
            PagingResult.Fail("error");
        }
        return  PagingResult.Success(communityInfoViews);
    }



    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView view){
        view.setCityID(ConvertUtils.CheckInt(view.getCityID()));
        view.setZoneID(ConvertUtils.CheckInt(view.getZoneID()));
        view.setDistrictID(ConvertUtils.CheckInt(view.getDistrictID()));
        view.setEstateName(ConvertUtils.CheckString(view.getEstateName()));
        view.setGscopeID(ConvertUtils.CheckInt(view.getGscopeID()));
        view.setWebDistrictID(ConvertUtils.CheckInt(view.getWebDistrictID()));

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
            if(view.getEstateID()!=null&& view.getEstateID()>0){
                AddEstateRequest request =new AddEstateRequest();
                request.setModel(estatePo);
                result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_EDITESTATE, request, result.getClass());
            }
            else {
                EditEstateRequest request =new EditEstateRequest();
                request.setModel(estatePo);
                result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDESTATE, request, result.getClass());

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
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_DELETEESTATE, request, result.getClass());
        return result;
    }
}
