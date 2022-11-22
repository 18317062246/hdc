package com.centaline.hdc.test.controller;

import com.alibaba.fastjson.JSON;
import com.centaline.hdc.apidubbo.entity.Constants;
import com.centaline.hdc.dubbo.impl.estate.IHouseDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.house.AddHouseRequest;
import com.centaline.hdc.entity.dto.request.house.MergeHouseRequest;
import com.centaline.hdc.entity.po.house.HousePo;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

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

        MergeHouseRequest request1 = JSON.parseObject("{\"isMergeContact\":true,\"isMergeDeal\":false,\"isMergeEntrust\":false,\"isMergeFollow\":false,\"isMergeKey\":false,\"isMergeSurvey\":false,\"originBuildingId\":68831,\"originHouseId\":3968741,\"targetHouseId\":3968760}",
                MergeHouseRequest.class);
        DataResult<Boolean> result1 = iHouseDubboService.mergeHouse(request1);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
}