package com.hdc.web.service;


import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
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

import java.util.List;


@Service
public class BigEstateService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @Autowired
    private DictionaryService dictionaryService;

    public PagingResult<CommunityInfoView> queryCommunityInfos(SearchEstateRequest queryCommunityInfoListRequest){

        DataResult<PageInfo<EstatePo>> result =new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_SEARCHESTATE, queryCommunityInfoListRequest, result.getClass());

        return ConvertUtils.EstatePosToCommunityInfoViews(result) ;
    }



    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView view){
        DataResult<Boolean> result = new DataResult<>();
        DataResult<List<EnumItemPo>> enumItemPosDataResult= dictionaryService.queryPropertyUsageEnumItemPos(view.getPropertyUsages());
        if(enumItemPosDataResult.getResultNo()==0){
            EstatePo estatePo=new EstatePo();
            estatePo.setEstateID(view.getEstateID());
            estatePo.setEstateAlias(view.getEstateAlias());
            estatePo.setEstateName(view.getEstateName());
            estatePo.setPropertyUsages(enumItemPosDataResult.getResult());
            estatePo.setCompletedYear(view.getCompleteYear());
            estatePo.setDetailAddress(view.getDetailAddress());
            estatePo.setLandNumber(view.getLandNumber());
            estatePo.setDistrictID(view.getDistrictID());
            estatePo.setZoneID(view.getZoneID());
            estatePo.setGscopeID(view.getGscopeID());
            estatePo.setCityID(view.getCityID());
            estatePo.setBusinessDistrictID(view.getWebDistrictID());

            estatePo.setCertName(view.getCertName());
            estatePo.setEstateWebName(view.getWebEstateName());
            estatePo.setAvgPrice(view.getAvgPrice());
            estatePo.setRoomNoRule(view.getRoomNoRule());
            estatePo.setIsHouseTypeImgLock(ConvertUtils.StringToBool(view.getCbx2()));
            estatePo.setIsEstateImgLock(ConvertUtils.StringToBool(view.getCbx3()));
            estatePo.setIsOnlyRent(ConvertUtils.StringToBool(view.getCbx4()));
            estatePo.setShowInWeb(ConvertUtils.StringToBool(view.getCbx5()));
            estatePo.setEstatePeerCompanyEstates(ConvertUtils.toEstatePeerCompanyEstatePos(view.getSinaName(),view.getSofangName(),view.getAnjukeName()));


            if(view.getEstateID()>0){
                AddEstateRequest request =new AddEstateRequest();
                request.setModel(estatePo);
                result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDESTATE, request, result.getClass());
            }
            else {
                EditEstateRequest request =new EditEstateRequest();
                request.setModel(estatePo);
                result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_EDITESTATE, request, result.getClass());

            }
        }
        else
        {
            result=DataResult.Fail(enumItemPosDataResult.getResultNo(),enumItemPosDataResult.getMessage());
        }
        return result;
    }

    public DataResult<Boolean> deleteCommunity(DeleteEstateRequest request){

        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_DELETEESTATE, request, result.getClass());
        return result;
    }
}
