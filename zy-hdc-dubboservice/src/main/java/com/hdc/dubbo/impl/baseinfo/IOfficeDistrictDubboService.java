package com.hdc.dubbo.impl.baseinfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.businessDistrict.SearchBusinessDistrictRequest;
import com.hdc.entity.dto.request.district.SearchDistrictRequest;
import com.hdc.entity.dto.request.officeDistrict.*;
import com.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.hdc.entity.po.baseInfo.OfficeDistrictPo;

import java.util.List;

/**
 * 写字楼战区
 *
 * @author wbluokang
 * */
public interface IOfficeDistrictDubboService {
    /**
     * 添加写字楼战区
     */
    DataResult<Boolean> addOfficeDistrict(AddOrUpdateOfficeDistrictRequest request);

    /**
     * 更新写字楼战区
     */
    DataResult<Boolean> updateOfficeDistrict(AddOrUpdateOfficeDistrictRequest request);

    /**
     * 根据id更新写字楼战区
     */
    DataResult<Boolean> deleteOfficeDistrict(DeleteOfficeDistrictRequest request);

    /**
     * 检查写字楼战区名字是否存在
     */
    DataResult<Boolean> checkOfficeDistrictName(CheckOfficeDistrictNameRequest request);

    /**
     * 获取所有写字楼战区
     */
    DataResult<List<OfficeDistrictPo>> getAllOfficeDistrict(GetAllOfficeDistrictRequest request);

    /**
     * 根据id查询写字楼战区
     */
    DataResult<OfficeDistrictPo> getOfficeDistrictById(GetOfficeDistrictByIdRequest request);


    /**
     * 搜索所有写字楼战区
     */
    DataResult<PageInfo<OfficeDistrictPo>> searchByCriteriaForPage(SearchOfficeDistrictRequest request);
}