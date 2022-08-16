package com.hdc.service.dubbo.third;

import com.hdc.apidubbo.dto.request.*;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcEstateImgResponse;
import com.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.hdc.apidubbo.impl.IHdcDubboService;
import com.hdc.service.service.third.HdcService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IHdcDubboService.class)
public class HdcDubboService implements IHdcDubboService {

    @Autowired
    private HdcService hdcService;

//    /**
//     * A+新增房源的时候新增楼盘字典房间
//     */
//    @Override
//    public HdcApiDataResult<String> addHouse(HdcAddHouseRequest request) {
//        return hdcService.addHouse(request);
//    }
//
//    /**
//     * A+根据房源keyid删除房间
//     */
//    @Override
//    public HdcApiDataResult<Boolean> deleteHouse(HdcDeleteHouseRequest request) {
//        return hdcService.deleteHouse(request);
//    }
//
//    /**
//     * A+回写房间的建筑面积，实用面积
//     */
//    @Override
//    public HdcApiDataResult<Boolean> updateHouse(HdcUpdateHouseRequest request) {
//        return hdcService.updateHouse(request);
//    }
//
//    /**
//     * A+/CCAI回写建筑面积，锁定房间
//     */
//    @Override
//    public HdcApiDataResult<Boolean> lockHouse(HdcLockHouseRequest request) {
//        return hdcService.lockHouse(request);
//    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    @Override
    public HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> houseTypeImg(HdcHouseTypeImgReguest request) {
        return hdcService.houseTypeImg(request);
    }

    /**
     * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
     **/
    @Override
    public HdcApiDataResult<Boolean> updateBuildingAndFloorByHouseAPlusId(UpdateBuildingAndFloorByHouseAPlusIdRequest request) {
        return hdcService.updateBuildingAndFloorByHouseAPlusId(request);
    }
//
//    /**
//     * 根据楼盘id获取小区图 栋座图
//     */
//    @Override
//    public HdcApiDataResult<List<HdcEstateImgResponse>> getEstateImg(HdcGetEstateImgReguest request) {
//        return hdcService.getEstateImg(request);
//    }
}