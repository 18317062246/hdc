package com.hdc.web.service;


import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.vo.BusinessZoneView;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.entity.vo.DistrictView;
import com.hdc.entity.vo.GscopeView;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class CommunityService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    static int num=1;
    public PagingResult<CommunityInfoView> queryCommunityInfos(Integer pageIndex, Integer pageSize,Integer districtID,Integer zoneID,
                                                               Integer gscopeID,String communityName){
        List<CommunityInfoView> communityInfoViews = new ArrayList<>();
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
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<CommunityInfoView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteCommunity(String[] estateIds){
        if (true) {
            return DataResult.Success(true);

        }
        HashMap<String, String> paramMap = new HashMap<>();
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }
}
