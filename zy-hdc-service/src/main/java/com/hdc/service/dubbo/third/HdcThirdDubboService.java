package com.hdc.service.dubbo.third;

import com.github.pagehelper.PageInfo;
import com.hdc.apidubbo.dto.request.HdcAddSimpleEstateRequest;
import com.hdc.apidubbo.dto.request.HdcGetHouseByHouseKeyIdRequest;
import com.hdc.apidubbo.dto.request.HdcGetHousesByCriteriaRequest;
import com.hdc.apidubbo.dto.request.HdcLockHouseRequest;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcHouseResponse;
import com.hdc.apidubbo.dto.response.HdcHouseByThirdResponse;
import com.hdc.apidubbo.impl.IHdcThirdDubboService;
import com.hdc.service.service.third.ThirdService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IHdcThirdDubboService.class)
public class HdcThirdDubboService implements IHdcThirdDubboService {
//    @Autowired
//    private ThirdService thirdService;
//
//    /**
//     * A+/CCAI回写建筑面积，锁定房间
//     */
//    @Override
//    public HdcApiDataResult<Boolean> lockHouse(HdcLockHouseRequest request) {
//        return thirdService.lockHouse(request);
//    }
//
//    /**
//     * 根据housekeyid 获取house信息
//     */
//    @Override
//    public HdcApiDataResult<HdcHouseResponse> getHouseByHouseKeyId(HdcGetHouseByHouseKeyIdRequest request) {
//        return thirdService.getHouseByHouseKeyId(request);
//    }
//
//    /**
//     * 根据筛选条件获取house信息
//     */
//    @Override
//    public HdcApiDataResult<PageInfo<HdcHouseByThirdResponse>> getHousesByCriteria(HdcGetHousesByCriteriaRequest request) {
//        return thirdService.getHousesByCriteria(request);
//    }
//
//    /**
//     * A+/CCAI回写建筑面积，锁定房间
//     */
//    @Override
//    public HdcApiDataResult<Boolean> addSimpleEstate(HdcAddSimpleEstateRequest request) {
//        return thirdService.addSimpleEstate(request);
//    }
}