package com.hdc.service.service.third;

import com.hdc.entity.dto.request.third.*;
import com.hdc.entity.po.estate.EstateTypeImgPo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * A+服务
 * */
@Service
public class A_Service {

    /**
     * A+新增房源的时候新增楼盘字典房间
     */
    public UUID addHouse(A_AddHouseRequest request) {
        return null;
    }

    /**
     * A+根据房源keyid删除房间
     */
    public Boolean deleteHouse(A_DeleteHouseRequest request) {
        return false;
    }

    /**
     * A+回写房间的建筑面积，实用面积
     */
    public Boolean updateHouse(A_UpdateHouseRequest request) {
        return false;
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public Boolean lockHouse(A_LockHouseRequest request) {
        return false;
    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    public List<EstateTypeImgPo> houseTypeImg(A_HouseTypeImgReguest request) {
        return null;
    }
}
