package com.hdc.web.api.third;

import com.hdc.dubbo.impl.third.IADubboService;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.request.third.*;
import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.third.HouseTypeImgThirdPo;
import com.hdc.utils.ConstantUtils;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * A+服务
 * */
@Slf4j
@Controller
@RequestMapping("/json/reply/")
public class A_Controller {

    @DubboReference(interfaceClass = IADubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IADubboService iaDubboService;

    /**
     * A+新增房源的时候新增楼盘字典房间
     */
    @ApiOperation(value = "A+新增房源的时候新增楼盘字典房间")
    @PostMapping("A_AddHouseRequest")
    @ResponseBody
    public ApiDataResult<String> addHouse(@RequestBody A_AddHouseRequest request) {
        return iaDubboService.addHouse(request);
    }

    /**
     * A+根据房源keyid删除房间
     */
    @ApiOperation(value = "A+根据房源keyid删除房间")
    @PostMapping("A_DeleteHouseRequest")
    @ResponseBody
    public ApiDataResult<Boolean> deleteHouse(@RequestBody A_DeleteHouseRequest request) {
        return iaDubboService.deleteHouse(request);
    }

    /**
     * A+回写房间的建筑面积，实用面积
     */
    @ApiOperation(value = "A+回写房间的建筑面积，实用面积")
    @PostMapping("A_UpdateHouseRequest")
    @ResponseBody
    public ApiDataResult<Boolean> updateHouse(@RequestBody A_UpdateHouseRequest request) {
        return iaDubboService.updateHouse(request);
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("A_LockHouseRequest")
    @ResponseBody
    public ApiDataResult<Boolean> lockHouse(@RequestBody A_LockHouseRequest request) {
        return iaDubboService.lockHouse(request);
    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    @ApiOperation(value = "根据楼盘Keyid或房间keyid获取户型图")
    @PostMapping("A_HouseTypeImgReguest")
    @ResponseBody
    public ApiDataResult<List<HouseTypeImgThirdPo>> houseTypeImg(@RequestBody A_HouseTypeImgReguest request) {
        return iaDubboService.houseTypeImg(request);
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    @ApiOperation(value = "根据楼盘id获取小区图 栋座图")
    @PostMapping("A_GetEstateImgReguest")
    @ResponseBody
    public ApiDataResult<List<EstateImgPo>> getEstateImg(@RequestBody A_GetEstateImgReguest request) {
        return iaDubboService.getEstateImg(request);
    }
}