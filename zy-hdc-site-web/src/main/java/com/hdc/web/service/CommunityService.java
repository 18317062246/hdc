package com.hdc.web.service;


import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.community.DeleteCommunityRequest;
import com.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.vo.CommunityDetailView;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;

@Service
public class CommunityService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    //static int num=1;
    public PagingResult<CommunityInfoView> queryCommunityInfos(SearchEstateRequest queryCommunityInfoListRequest){
/*        List<CommunityInfoView> communityInfoViews = new ArrayList<>();
        communityInfoViews.add(new CommunityInfoView(1,"大盘1"+num, 1+num));
        communityInfoViews.add(new CommunityInfoView(2,"大盘2"+num, 2+num));
        communityInfoViews.add(new CommunityInfoView(3,"大盘3"+num, 3+num));
        communityInfoViews.add(new CommunityInfoView(4,"大盘4"+num, 4+num));
        communityInfoViews.add(new CommunityInfoView(5,"大盘5"+num, 5+num));
        if (true) {
            PagingResult<CommunityInfoView> pagingResult = new PagingResult<>();
            pagingResult.setData(communityInfoViews);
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

        DataResult<PageInfo<EstatePo>> result =new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_SEARCHESTATE, queryCommunityInfoListRequest, result.getClass());

        return ConvertUtils.EstatePosToCommunityInfoViews(result) ;
    }



    public DataResult<CommunityDetailView> queryCommunityDetail(Integer estateID){
        if (true) {
            return DataResult.Success(new CommunityDetailView("大盘名","地址",1,1));
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<CommunityDetailView> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }
    public DataResult<Boolean> editCommunityDetail(@RequestBody CommunityDetailView communityDetailView){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteCommunity(DeleteCommunityRequest request){
        if (true) {
            return DataResult.Success(true);
        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }
}
