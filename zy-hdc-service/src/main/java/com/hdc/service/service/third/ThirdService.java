package com.hdc.service.service.third;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.third.AddSimpleEstateRequest;
import com.hdc.entity.dto.request.third.GetHouseByHouseKeyIdRequest;
import com.hdc.entity.dto.request.third.GetHousesByCriteriaRequest;
import com.hdc.entity.dto.request.third.LockHouseRequest;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.third.HouseByThirdPo;
import org.springframework.stereotype.Service;

/**
 *
 * */
@Service
public class ThirdService {

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public Boolean lockHouse(LockHouseRequest request) {
        return false;
    }

    /**
     * 根据housekeyid 获取house信息
     */
    public HousePo getHouseByHouseKeyId(GetHouseByHouseKeyIdRequest request) {
        return null;
    }

    /**
     * 根据筛选条件获取house信息
     */
    public PageInfo<HouseByThirdPo> getHousesByCriteria(GetHousesByCriteriaRequest request) {
        return null;
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public Boolean addSimpleEstate(AddSimpleEstateRequest request) {
        return false;
    }
}
