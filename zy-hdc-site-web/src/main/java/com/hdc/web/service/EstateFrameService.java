package com.hdc.web.service;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.estateFrame.QueryEstateFrameBuildingInfoListRequest;
import com.hdc.entity.vo.EstateFrameDetailView;
import com.hdc.entity.vo.EstateFrameInfoView;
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

    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(Integer estateID){
        if (true) {
            return DataResult.Success(new EstateFrameDetailView("大盘名",1,1,true));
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
    public PagingResult<EstateFrameInfoView> queryEstateFrameBuildingInfoList(QueryEstateFrameBuildingInfoListRequest request){
        List<EstateFrameInfoView> views = new ArrayList<>();
        views.add(new EstateFrameInfoView(1,"大盘1"+num));
        views.add(new EstateFrameInfoView(2,"大盘2"+num));
        views.add(new EstateFrameInfoView(3,"大盘3"+num));
        views.add(new EstateFrameInfoView(4,"大盘4"+num));
        views.add(new EstateFrameInfoView(5,"大盘5"+num));
        if (true) {
            PagingResult<EstateFrameInfoView> pagingResult = new PagingResult<>();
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
        PagingResult<EstateFrameInfoView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }
}
