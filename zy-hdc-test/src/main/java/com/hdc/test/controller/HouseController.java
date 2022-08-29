package com.hdc.test.controller;

import com.alibaba.fastjson.JSON;
import com.hdc.apidubbo.entity.Constants;
import com.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.dubbo.impl.estate.IHouseDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.estate.AddEstateRequest;
import com.hdc.entity.dto.request.house.AddHouseRequest;
import com.hdc.entity.dto.request.house.GetAPlusHouseMappingRequest;
import com.hdc.entity.dto.request.house.HousePropertyChiefRequest;
import com.hdc.entity.dto.request.house.MergeHouseRequest;
import com.hdc.entity.dto.response.aplus.AplusDataResult;
import com.hdc.entity.dto.response.aplus.NavigationResponse;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.house.ORMHouseIDPo;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/house")
public class HouseController {
    @DubboReference(interfaceClass = IHouseDubboService.class, registry = Constants.DUBBO_HDC)
    private IHouseDubboService iHouseDubboService;


    @RequestMapping("/addHouse")
    public void addEstate() {
        AddHouseRequest request = new AddHouseRequest();
        HousePo po = new HousePo();
        po.setBuildingID(61l);
        po.setRoomNo("9223");
        po.setFloor(1);
        po.setFloorName("1");
        request.setModel(po);
        DataResult<Boolean> result1 = iHouseDubboService.addHouse(request);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }

    @RequestMapping("/mergeHouse")
    public void mergeHouse() {
        GetAPlusHouseMappingRequest request = new GetAPlusHouseMappingRequest();
        List<Long> tem = new ArrayList<>();
        tem.add(17l);
        tem.add(18l);
        String ss = JSON.toJSONString(tem);
        request.setHouseId(tem);
        DataResult<List<ORMHouseIDPo>> resulst = iHouseDubboService.getAPlusHouseMapping(request);
        MergeHouseRequest request1 = JSON.parseObject("{\"isMergeContact\":true,\"isMergeDeal\":true,\"isMergeEntrust\":true,\"isMergeFollow\":true,\"isMergeKey\":true,\"isMergeSurvey\":true,\"originBuildingId\":16,\"originHouseId\":789,\"propertyChiefDeptKeyId\":\"08020110-0005-5b5f-85dd-20fe51058a92\",\"propertyChiefKeyId\":\"5dfeba73-2291-4ed7-a98b-2937bd83d1ca\",\"targetHouseId\":786}",
                MergeHouseRequest.class);
        DataResult<Boolean> result1 = iHouseDubboService.mergeHouse(request1);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
}