package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.district.UpdateDistrictRequest;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.vo.CityView;
import com.hdc.entity.vo.DistrictView;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DictionaryService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    /**
     * 行政区
     * @return
     */
    public DataResult<PageInfo<DistrictPo>> queryDistricts(Map<String, String> paramMap) {
        DataResult<PageInfo<DistrictPo>> result = new DataResult<PageInfo<DistrictPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_SEARCH_DISTRICT, paramMap, result.getClass());
        return result;
    }

    /**
     * getDisInfoById
     *
     * @return
     */
    public DataResult<DistrictView> getDisInfoById(Map<String, String> paramMap) {
        DataResult<DistrictView> result = new DataResult<DistrictView>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_GTDISTRICTBYID, paramMap, result.getClass());
        return result;
    }

    /**
     * districtCheck
     *
     * @return
     */
    public DataResult<Boolean> districtCheck(Map<String, String> paramMap) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_CHECKDISTRICTNAME, paramMap, result.getClass());
        return result;
    }

    /**
     * deleteDistrictById
     *
     * @return
     */
    public DataResult<Integer> deleteDistrictById(Map<String, String> paramMap) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_DELETEDISTRICTBYID, paramMap, result.getClass());
        return result;
    }

    /**
     * addDistrict
     *
     * @return
     */
    public DataResult<Integer> addDistrict(Map<String, String> paramMap) {
        DataResult<Integer> result = new DataResult<Integer>();
        UpdateDistrictRequest request = new UpdateDistrictRequest();
        DistrictPo districtPo = new DistrictPo();
        districtPo.setDistrictName(paramMap.get("districtName"));
        districtPo.setLongitudes(Float.valueOf(paramMap.get("longitudes")));
        districtPo.setLatitudes(Float.valueOf(paramMap.get("latitudes")));
        districtPo.setSequence(Integer.valueOf(paramMap.get("sequence")));
        districtPo.setShowInWeb(Boolean.valueOf(paramMap.get("showInWeb")));
        districtPo.setCreateTime(new Date());
        request.setModel(districtPo);
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_ADDDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * updateDistrict
     *
     * @return
     */
    public DataResult<Integer> updateDistrict(Map<String, String> paramMap) {
        DataResult<Integer> result = new DataResult<Integer>();
        UpdateDistrictRequest request = new UpdateDistrictRequest();
        DistrictPo districtPo = new DistrictPo();
        districtPo.setDistrictID(Integer.valueOf(paramMap.get("districtID")));
        districtPo.setDistrictName(paramMap.get("districtName"));
        districtPo.setLongitudes(Float.valueOf(paramMap.get("longitudes")));
        districtPo.setLatitudes(Float.valueOf(paramMap.get("latitudes")));
        districtPo.setSequence(Integer.valueOf(paramMap.get("sequence")));
        districtPo.setShowInWeb(Boolean.valueOf(paramMap.get("showInWeb")));
        districtPo.setUpdateTime(new Date());
        request.setModel(districtPo);
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_UPDATEDISTRICT, request, result.getClass());
        return result;
    }

}
