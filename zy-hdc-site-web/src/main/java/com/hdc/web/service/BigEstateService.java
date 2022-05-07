package com.hdc.web.service;


import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.estate.AddEstateRequest;
import com.hdc.entity.dto.request.estate.DeleteEstateRequest;
import com.hdc.entity.dto.request.estate.EditEstateRequest;
import com.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.entity.vo.EstateFrameDetailView;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;



@Service
public class BigEstateService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    public PagingResult<CommunityInfoView> queryCommunityInfos(SearchEstateRequest queryCommunityInfoListRequest){

        DataResult<PageInfo<EstatePo>> result =new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_SEARCHESTATE, queryCommunityInfoListRequest, result.getClass());

        return ConvertUtils.EstatePosToCommunityInfoViews(result) ;
    }



    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView view){



        EstatePo estatePo=new EstatePo();
        estatePo.setEstateID(view.getEstateID());
        estatePo.setEstateAlias(view.getEstateAlias());
        estatePo.setEstateName(view.getEstateName());
        estatePo.setPropertyUsages(null);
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
        estatePo.setIsHouseTypeImgLock(view.getCbx2());
        estatePo.setIsEstateImgLock(view.getCbx3());
        estatePo.setIsOnlyRent(view.getCbx4());
        estatePo.setShowInWeb(view.getCbx5());
        estatePo.setEstatePeerCompanyEstates(ConvertUtils.toEstatePeerCompanyEstatePos(view.getSinaName(),view.getSofangName(),view.getAnjukeName()));
        DataResult<Boolean> result = new DataResult<>();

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


        return result;
    }

    public DataResult<Boolean> deleteCommunity(DeleteEstateRequest request){

        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_DELETEESTATE, request, result.getClass());
        return result;
    }
}
