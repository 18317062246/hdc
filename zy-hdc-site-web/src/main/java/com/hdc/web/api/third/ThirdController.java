package com.hdc.web.api.third;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.third.IThirdDubboService;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.request.third.AddSimpleEstateRequest;
import com.hdc.entity.dto.request.third.GetHouseByHouseKeyIdRequest;
import com.hdc.entity.dto.request.third.GetHousesByCriteriaRequest;
import com.hdc.entity.dto.request.third.LockHouseRequest;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.third.HouseByThirdPo;
import com.hdc.utils.ConstantUtils;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 *
 * */
@Slf4j
@Controller
@RequestMapping("/json/reply/")
public class ThirdController {


    @DubboReference(interfaceClass = IThirdDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IThirdDubboService thirdDubboService;

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("LockHouseRequest")
    @ResponseBody
    public ApiDataResult<Boolean> lockHouse(@RequestBody LockHouseRequest request) {
        return thirdDubboService.lockHouse(request);
    }

    /**
     * 根据housekeyid 获取house信息
     */
    @ApiOperation(value = " 根据housekeyid 获取house信息")
    @GetMapping("GetHouseByHouseKeyIdRequest")
    @ResponseBody
    public ApiDataResult<HousePo> getHouseByHouseKeyId(@RequestBody GetHouseByHouseKeyIdRequest request) {
        return thirdDubboService.getHouseByHouseKeyId(request);
    }

    /**
     * 根据筛选条件获取house信息
     */
    @ApiOperation(value = "根据筛选条件获取house信息")
    @GetMapping("GetHousesByCriteriaRequest")
    @ResponseBody
    public ApiDataResult<PageInfo<HouseByThirdPo>> getHousesByCriteria(@RequestBody GetHousesByCriteriaRequest request) {
        return thirdDubboService.getHousesByCriteria(request);
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("AddSimpleEstateRequest")
    @ResponseBody
    public ApiDataResult<Boolean> addSimpleEstate(@RequestBody AddSimpleEstateRequest request) {
        return thirdDubboService.addSimpleEstate(request);
    }
}