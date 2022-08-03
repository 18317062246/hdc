package com.hdc.apidubbo.impl;

import com.github.pagehelper.PageInfo;
import com.hdc.apidubbo.dto.request.HdcAddSimpleEstateRequest;
import com.hdc.apidubbo.dto.request.HdcGetHouseByHouseKeyIdRequest;
import com.hdc.apidubbo.dto.request.HdcGetHousesByCriteriaRequest;
import com.hdc.apidubbo.dto.request.HdcLockHouseRequest;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcHouseResponse;
import com.hdc.apidubbo.dto.response.HdcHouseByThirdResponse;

/**
 * 提供给第三方接口
 * */
public interface IHdcThirdDubboService {

//    /**
//     * A+/CCAI回写建筑面积，锁定房间
//     */
//    HdcApiDataResult<Boolean> lockHouse(HdcLockHouseRequest request);
//
//    /**
//     * 根据housekeyid 获取house信息
//     */
//    HdcApiDataResult<HdcHouseResponse> getHouseByHouseKeyId(HdcGetHouseByHouseKeyIdRequest request);
//
//    /**
//     * 根据筛选条件获取house信息
//     */
//    HdcApiDataResult<PageInfo<HdcHouseByThirdResponse>> getHousesByCriteria(HdcGetHousesByCriteriaRequest request);
//
//    /**
//     * A+/CCAI回写建筑面积，锁定房间
//     */
//    HdcApiDataResult<Boolean> addSimpleEstate(HdcAddSimpleEstateRequest request);
}