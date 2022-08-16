package com.hdc.apidubbo.impl;

import com.hdc.apidubbo.dto.request.*;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcEstateImgResponse;
import com.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;

import java.util.List;

/**
 * A+服务
 * */
public interface IHdcDubboService {
//    /**
//     * A+新增房源的时候新增楼盘字典房间
//     */
//    HdcApiDataResult<String> addHouse(HdcAddHouseRequest request);
//
//    /**
//     * A+根据房源keyid删除房间
//     */
//    HdcApiDataResult<Boolean> deleteHouse(HdcDeleteHouseRequest request);
//
//    /**
//     * A+回写房间的建筑面积，实用面积
//     */
//    HdcApiDataResult<Boolean> updateHouse(HdcUpdateHouseRequest request);
//
//    /**
//     * A+/CCAI回写建筑面积，锁定房间
//     */
//    HdcApiDataResult<Boolean> lockHouse(HdcLockHouseRequest request);

    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> houseTypeImg(HdcHouseTypeImgReguest request);

    /**
     * 根据楼盘id获取小区图 栋座图
     */
   // HdcApiDataResult<List<HdcEstateImgResponse>> getEstateImg(HdcGetEstateImgReguest request);

    /**
     * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
     **/
    HdcApiDataResult<Boolean> updateBuildingAndFloorByHouseAPlusId(UpdateBuildingAndFloorByHouseAPlusIdRequest request);
}