package com.hdc.service.dubbo.third;

import com.hdc.dubbo.impl.third.IADubboService;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.request.third.*;
import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.third.HouseTypeImgThirdPo;
import com.hdc.service.service.third.A_Service;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IADubboService.class)
public class ADubboService implements IADubboService {

    @Autowired
    private A_Service a_service;

    /**
     * A+新增房源的时候新增楼盘字典房间
     */
    @Override
    public ApiDataResult<String> addHouse(A_AddHouseRequest request) {
        return a_service.addHouse(request);
    }

    /**
     * A+根据房源keyid删除房间
     */
    @Override
    public ApiDataResult<Boolean> deleteHouse(A_DeleteHouseRequest request) {
        return a_service.deleteHouse(request);
    }

    /**
     * A+回写房间的建筑面积，实用面积
     */
    @Override
    public ApiDataResult<Boolean> updateHouse(A_UpdateHouseRequest request) {
        return a_service.updateHouse(request);
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @Override
    public ApiDataResult<Boolean> lockHouse(A_LockHouseRequest request) {
        return a_service.lockHouse(request);
    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    @Override
    public ApiDataResult<List<HouseTypeImgThirdPo>> houseTypeImg(A_HouseTypeImgReguest request) {
        return a_service.houseTypeImg(request);
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    @Override
    public ApiDataResult<List<EstateImgPo>> getEstateImg(A_GetEstateImgReguest request) {
        return a_service.getEstateImg(request);
    }
}