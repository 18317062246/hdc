package com.hdc.service.dubbo.third;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.third.IThirdDubboService;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.request.third.*;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.third.HouseByThirdPo;
import com.hdc.service.service.third.ThirdService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IThirdDubboService.class)
public class ThirdDubboService implements IThirdDubboService {
    @Autowired
    private ThirdService thirdService;

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @Override
    public ApiDataResult<Boolean> lockHouse(LockHouseRequest request) {
        return thirdService.lockHouse(request);
    }

    /**
     * 根据housekeyid 获取house信息
     */
    @Override
    public ApiDataResult<HousePo> getHouseByHouseKeyId(GetHouseByHouseKeyIdRequest request) {
        return thirdService.getHouseByHouseKeyId(request);
    }

    /**
     * 根据筛选条件获取house信息
     */
    @Override
    public ApiDataResult<PageInfo<HouseByThirdPo>> getHousesByCriteria(GetHousesByCriteriaRequest request) {
        return thirdService.getHousesByCriteria(request);
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    @Override
    public ApiDataResult<Boolean> addSimpleEstate(AddSimpleEstateRequest request) {
        return thirdService.addSimpleEstate(request);
    }
}