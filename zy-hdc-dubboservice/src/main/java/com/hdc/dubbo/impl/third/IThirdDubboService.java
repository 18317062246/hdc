package com.hdc.dubbo.impl.third;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.request.third.AddSimpleEstateRequest;
import com.hdc.entity.dto.request.third.GetHouseByHouseKeyIdRequest;
import com.hdc.entity.dto.request.third.GetHousesByCriteriaRequest;
import com.hdc.entity.dto.request.third.LockHouseRequest;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.third.HouseByThirdPo;

/**
 * 提供给第三方接口
 * */
public interface IThirdDubboService {

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    ApiDataResult<Boolean> lockHouse(LockHouseRequest request);

    /**
     * 根据housekeyid 获取house信息
     */
    ApiDataResult<HousePo> getHouseByHouseKeyId(GetHouseByHouseKeyIdRequest request);

    /**
     * 根据筛选条件获取house信息
     */
    ApiDataResult<PageInfo<HouseByThirdPo>> getHousesByCriteria(GetHousesByCriteriaRequest request);

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    ApiDataResult<Boolean> addSimpleEstate(AddSimpleEstateRequest request);
}