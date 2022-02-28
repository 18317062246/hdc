package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.district.*;
import com.hdc.entity.po.baseInfo.DistrictPo;
import org.springframework.stereotype.Service;

/**
 * 行政区Service
 * */
@Service
public class DistrictService {
    /**
     * 根据行政区ID查找行政区
     */
    public DistrictPo getDistrictById(GetDistrictByIdRequest request) {
        return null;
    }

    /**
     * 添加行政区
     */
    public Integer addDistrict(AddDistrictRequest request) {
        return 0;
    }

    /**
     * 根据ID更新行政区信息
     */
    public Integer updateDistrict(UpdateDistrictRequest request) {
        return 0;
    }

    /**
     * 行政区搜索
     */
    public PageInfo<DistrictPo> searchDistrict(SearchDistrictRequest request) {
        return null;
    }

    /**
     * 根据行政区ID删除行政区
     */
    public Integer deleteDistrictById(DeleteDistrictByIdRequest request) {
        return 0;
    }

    /**
     * 检查行政区名字是否存在
     */
    public Boolean checkDistrictName(CheckDistrictNameRequest request) {
        return false;
    }
}