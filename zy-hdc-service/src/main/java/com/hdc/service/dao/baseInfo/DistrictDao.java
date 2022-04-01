package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.request.district.CheckDistrictNameRequest;
import com.hdc.entity.dto.request.district.DeleteDistrictByIdRequest;
import com.hdc.entity.dto.request.station.BatchDeleteStationRequest;
import com.hdc.entity.dto.request.station.CheckStationNameRequest;
import com.hdc.entity.dto.request.street.DeleteStreetByIdRequest;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.po.baseInfo.StationPo;
import com.hdc.entity.po.baseInfo.StreetPo;
import com.hdc.entity.po.criteria.DistrictCriteria;
import com.hdc.entity.po.criteria.StationCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.DistrictMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class DistrictDao implements IBaseDao<DistrictPo, Integer> {
    @Resource
    private DistrictMapper districtMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 添加行政区信息
     */
    @Override
    public DistrictPo insert(DistrictPo t) {
        t.setCreateTime(new Date());
        t.setUpdateTime(new Date());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserName());
        Integer insert = districtMapper.insert(t);
        t.setDistrictID(insert);
        return insert > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    /**
     * 更新行政区信息
     */
    @Override
    public Integer updateById(DistrictPo t) {
        t.setUpdateTime(new Date());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUserNo(authUserUtils.getCurrentUserInfo().getUserName());
        return districtMapper.updateById(t);
    }

    /**
     * 根据id查找行政区信息
     */
    @Override
    public DistrictPo getById(Integer integer) {
        return districtMapper.getById(integer);
    }


    /**
     * 搜索行政区
     */
    public PageInfo<DistrictPo> searchDistrict(DistrictCriteria request) {
        request.setCityId(authUserUtils.getCurrentCityId());
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<DistrictPo> resultList = districtMapper.searchDistrict(request);
        PageInfo<DistrictPo> pageResult = new PageInfo<DistrictPo>(resultList);
        return pageResult;
    }

    public List<DistrictPo> getAllDistrict(DistrictCriteria request) {
        return  districtMapper.searchDistrict(request);
    }

    /**
     * 根据行政区id列表批量删除行政区
     */
    public Integer deleteDistrict(DeleteDistrictByIdRequest request){
        return districtMapper.deleteStation(request.getDistrictId(),authUserUtils.getCurrentUserInfo().getUserNo(),authUserUtils.getCurrentUserInfo().getUserName());
    }


    /**
     * 检查是否重复
     */
    public Boolean checkDistrictNameRequest(CheckDistrictNameRequest request){
        Integer integer = districtMapper.checkDistrictNameRequest(request.getDistrictId(),request.getDistrictName(),request.getCityId());
        return integer == 0;
    }

    /**
     * 检查是否可删除
     */
    public List<String> checkDelete(DeleteDistrictByIdRequest request){
        return districtMapper.checkDelete(request.getDistrictId());
    }

}