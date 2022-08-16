package com.hdc.test.controller;

import com.hdc.apidubbo.entity.Constants;
import com.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.hdc.entity.dto.request.building.UpdateBuildingCompleteYearRequest;
import com.hdc.entity.dto.request.estate.AddEstateRequest;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstatePo;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/Building")
public class BuildingController {
    @DubboReference(interfaceClass = IBuildingDubboService.class, registry = Constants.DUBBO_HDC)
    private IBuildingDubboService iBuildingDubboService;



    @RequestMapping("/updateBuildingCompleteYear")
    public void addEstate() {
//        UpdateBuildingCompleteYearRequest request=new UpdateBuildingCompleteYearRequest();
//        request.setBuildingIds(new ArrayList<>());
//        request.getBuildingIds().add(283919l);
//        request.getBuildingIds().add(283920l);
//        request.setCompleteYear(2022);
//        DataResult<Boolean>  result=iBuildingDubboService.updateBuildingCompleteYear(request);
//        GetBuildingByIdRequest request1=new GetBuildingByIdRequest();
//        request1.setBuildingId(283919l);
//        DataResult<BuildingPo> buildingPoDataResult=iBuildingDubboService.getBuildingById(request1);
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(buildingPoDataResult.getResult().getCompleteYear());
//        int year = calendar.get(Calendar.YEAR);
//
//        System.out.println("返回结果："+ buildingPoDataResult.getResult().getBuildingID()+" " + year);
//        request1.setBuildingId(283920l);
//
//        buildingPoDataResult=iBuildingDubboService.getBuildingById(request1);
//
//
//        calendar.setTime(buildingPoDataResult.getResult().getCompleteYear());
//         year = calendar.get(Calendar.YEAR);
       // System.out.println("返回结果："+ buildingPoDataResult.getResult().getBuildingID()+" " + year);


    }
}