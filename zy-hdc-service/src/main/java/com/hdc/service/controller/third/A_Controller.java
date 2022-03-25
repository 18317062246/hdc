package com.hdc.service.controller.third;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.third.*;
import com.hdc.entity.po.estate.EstateTypeImgPo;
import com.hdc.service.service.third.A_Service;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.UUID;

/**
 * A+服务
 * */
@Slf4j
@Controller
@RequestMapping("a")
public class A_Controller {

    @Autowired
    private A_Service a_service;

    /**
     * A+新增房源的时候新增楼盘字典房间
     */
    @ApiOperation(value = "A+新增房源的时候新增楼盘字典房间")
    @PostMapping("addHouse")
    @ResponseBody
    public DataResult<String> addHouse(@RequestBody A_AddHouseRequest request) {
        return DataResult.Success(a_service.addHouse(request));
    }

    /**
     * A+根据房源keyid删除房间
     */
    @ApiOperation(value = "A+根据房源keyid删除房间")
    @PostMapping("deleteHouse")
    @ResponseBody
    public DataResult<Boolean> deleteHouse(@RequestBody A_DeleteHouseRequest request) {
        return DataResult.Success(a_service.deleteHouse(request));
    }

    /**
     * A+回写房间的建筑面积，实用面积
     */
    @ApiOperation(value = "A+回写房间的建筑面积，实用面积")
    @PostMapping("updateHouse")
    @ResponseBody
    public DataResult<Boolean> updateHouse(@RequestBody A_UpdateHouseRequest request) {
        return DataResult.Success(a_service.updateHouse(request));
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @ApiOperation(value = "A+/CCAI回写建筑面积，锁定房间")
    @PostMapping("lockHouse")
    @ResponseBody
    public DataResult<Boolean> lockHouse(@RequestBody A_LockHouseRequest request) {
        return DataResult.Success(a_service.lockHouse(request));
    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    @ApiOperation(value = "根据楼盘Keyid或房间keyid获取户型图")
    @PostMapping("houseTypeImg")
    @ResponseBody
    public DataResult<List<EstateTypeImgPo>> houseTypeImg(@RequestBody A_HouseTypeImgReguest request) {
        return DataResult.Success(a_service.houseTypeImg(request));
    }
}