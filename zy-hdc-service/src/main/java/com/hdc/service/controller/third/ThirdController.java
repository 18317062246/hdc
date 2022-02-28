package com.hdc.service.controller.third;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.third.AddSimpleEstateRequest;
import com.hdc.entity.dto.request.third.GetHouseByHouseKeyIdRequest;
import com.hdc.entity.dto.request.third.GetHousesByCriteriaRequest;
import com.hdc.entity.dto.request.third.LockHouseRequest;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.third.HouseByThirdPo;
import com.hdc.service.service.third.ThirdService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 *
 * */
@Slf4j
@Controller
@RequestMapping("third")
public class ThirdController {
    @Autowired
    private ThirdService thirdService;

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("lockHouse")
    @ResponseBody
    public DataResult<Boolean> lockHouse(@RequestBody LockHouseRequest request) {
        return DataResult.Success(thirdService.lockHouse(request));
    }

    /**
     * 根据housekeyid 获取house信息
     */
    @ApiOperation(value = " 根据housekeyid 获取house信息")
    @PostMapping("getHouseByHouseKeyId")
    @ResponseBody
    public DataResult<HousePo> getHouseByHouseKeyId(@RequestBody GetHouseByHouseKeyIdRequest request) {
        return DataResult.Success(thirdService.getHouseByHouseKeyId(request));
    }

    /**
     * 根据筛选条件获取house信息
     */
    @ApiOperation(value = "根据筛选条件获取house信息")
    @PostMapping("getHousesByCriteria")
    @ResponseBody
    public DataResult<PageInfo<HouseByThirdPo>> getHousesByCriteria(@RequestBody GetHousesByCriteriaRequest request) {
        return DataResult.Success(thirdService.getHousesByCriteria(request));
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("addSimpleEstate")
    @ResponseBody
    public DataResult<Boolean> addSimpleEstate(@RequestBody AddSimpleEstateRequest request) {
        return DataResult.Success(thirdService.addSimpleEstate(request));
    }
}
