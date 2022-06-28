package com.hdc.dubbo.impl.third;

import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.request.third.*;
import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.third.HouseTypeImgThirdPo;

import java.util.List;

/**
 * A+服务
 * */
public interface IADubboService {
    /**
     * A+新增房源的时候新增楼盘字典房间
     */
    ApiDataResult<String> addHouse(A_AddHouseRequest request);

    /**
     * A+根据房源keyid删除房间
     */
    ApiDataResult<Boolean> deleteHouse(A_DeleteHouseRequest request);

    /**
     * A+回写房间的建筑面积，实用面积
     */
    ApiDataResult<Boolean> updateHouse(A_UpdateHouseRequest request);

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    ApiDataResult<Boolean> lockHouse(A_LockHouseRequest request);


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    ApiDataResult<List<HouseTypeImgThirdPo>> houseTypeImg(A_HouseTypeImgReguest request);

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    ApiDataResult<List<EstateImgPo>> getEstateImg(A_GetEstateImgReguest request);

}