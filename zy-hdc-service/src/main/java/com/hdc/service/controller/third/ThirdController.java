package com.hdc.service.controller.third;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.request.third.AddSimpleEstateRequest;
import com.hdc.entity.dto.request.third.GetHouseByHouseKeyIdRequest;
import com.hdc.entity.dto.request.third.GetHousesByCriteriaRequest;
import com.hdc.entity.dto.request.third.LockHouseRequest;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.third.HouseByThirdPo;
import com.hdc.service.handler.BasicAuthorizationCheck;
import com.hdc.service.service.third.ThirdService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 *
 * */
@Slf4j
@Controller
@RequestMapping("/json/reply/")
public class ThirdController {
    @Autowired
    private ThirdService thirdService;

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("LockHouseRequest")
    @ResponseBody
    //@BasicAuthorizationCheck("LockHouseRequest")
    public ApiDataResult<Boolean> lockHouse(@RequestBody LockHouseRequest request) {
        return thirdService.lockHouse(request);
    }

    /**
     * 根据housekeyid 获取house信息
     */
    @ApiOperation(value = " 根据housekeyid 获取house信息")
    @GetMapping("GetHouseByHouseKeyIdRequest")
    @ResponseBody
    @BasicAuthorizationCheck("GetHouseByHouseKeyIdRequest")
    public ApiDataResult<HousePo> getHouseByHouseKeyId(@RequestBody GetHouseByHouseKeyIdRequest request) {
        return thirdService.getHouseByHouseKeyId(request);
    }

    /**
     * 根据筛选条件获取house信息
     */
    @ApiOperation(value = "根据筛选条件获取house信息")
    @GetMapping("GetHousesByCriteriaRequest")
    @ResponseBody
    @BasicAuthorizationCheck("GetHousesByCriteriaRequest")
    public ApiDataResult<PageInfo<HouseByThirdPo>> getHousesByCriteria(@RequestBody GetHousesByCriteriaRequest request) {
        return thirdService.getHousesByCriteria(request);
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("AddSimpleEstateRequest")
    @ResponseBody
    @BasicAuthorizationCheck("AddSimpleEstateRequest")
    public ApiDataResult<Boolean> addSimpleEstate(@RequestBody AddSimpleEstateRequest request) {
        return thirdService.addSimpleEstate(request);
    }
}