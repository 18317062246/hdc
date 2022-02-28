package com.hdc.service.service.estate;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.house.*;
import com.hdc.entity.po.estate.EstateTypeImgPo;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.house.HousePropertyChiefPo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 房间服务
 * */
@Service
public class HouseService {
    /**
     * 房间列表分页查询
     */
    public PageInfo<List<HousePo>> searchHouse(SearchHouseRequest request) {
        return null;
    }

    /**
     * 房间列表集合
     */
    public List<HousePo> searchHouseList(SearchHouseListRequest request) {
        return null;
    }

    /**
     * 批量添加房间
     */
    public Boolean batchGenerateHouse(BatchGenerateHouseRequest request) {
        return false;
    }

    /**
     * 编辑房间
     */
    public Integer editHouse(EditHouseRequest request) {
        return 0;
    }

    /**
     * 添加房间
     */
    public Long addHouse(AddHouseRequest request) {
        return 0L;
    }

    /**
     * 根据房间id 获取房间信息
     */
    public HousePo getHouseById(GetHouseByIdRequest request) {
        return null;
    }

    /**
     * 删除房间
     */
    public Boolean deleteHouse(DeleteHouseRequest request) {
        return false;
    }

    /**
     * 批量转移房间
     */
    public Boolean batchTransferHouse(BatchTransferHouseRequest request) {
        return false;
    }

    /**
     * 合并房间
     */
    public Boolean mergeHouse(MergeHouseRequest request) {
        return false;
    }

    /**
     * 获取房间对应房源归属人信息
     */
    public List<HousePropertyChiefPo> housePropertyChief(HousePropertyChiefRequest request) {
        return null;
    }


    /**
     * 根据房间id集合设置房间锁定/解锁
     */
    public Boolean batchSetLockHouse(BatchSetLockHouseRequest request) {
        return false;
    }

    /**
     * 根设置户型图关联
     */
    public Boolean setHouseTypeImgLink(SetHouseTypeImgLinkRequest request) {
        return false;
    }

    /**
     * 取消户型图关联
     */
    public Boolean cancelHouseTypeImgLink(CancelHouseTypeImgLinkRequest request) {
        return false;
    }


    /**
     * 根据房间id 获取关联户型图信息
     */
    public List<EstateTypeImgPo> getHouseTypeImgById(GetHouseTypeImgByIdRequest request) {
        return null;
    }

    /**
     * 批量修改房间信息
     */
    public Boolean batchUpdateHouse(BatchUpdateHouseRequest request) {
        return false;
    }

    /**
     * 批量设置一手房
     */
    public Boolean batchSetIsNewHouse(BatchSetIsNewHouseRequest request) {
        return false;
    }

    /**
     * 根据栋座id获取单元名
     */
    public List<String> getUnitNamesByBuildingId(GetUnitNamesByBuildingIdRequest request) {
        return null;
    }
}