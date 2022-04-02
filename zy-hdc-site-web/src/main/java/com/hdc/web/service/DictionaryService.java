package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.businessZone.*;
import com.hdc.entity.dto.request.district.*;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.vo.DistrictView;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.commons.lang3.StringUtils;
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
    public DataResult<PageInfo<DistrictPo>> searchDistrict(SearchDistrictRequest request) {
        DataResult<PageInfo<DistrictPo>> result = new DataResult<PageInfo<DistrictPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_SEARCH_DISTRICT, request, result.getClass());
        return result;
    }

    /**
     * getDisInfoById
     *
     * @return
     */
    public DataResult<DistrictView> getDisInfoById(GetDistrictByIdRequest request) {
        DataResult<DistrictView> result = new DataResult<DistrictView>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_GTDISTRICTBYID, request, result.getClass());
        return result;
    }

    /**
     * districtCheck
     *
     * @return
     */
    public DataResult<Boolean> districtCheck(CheckDistrictNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_CHECKDISTRICTNAME, request, result.getClass());
        return result;
    }

    /**
     * deleteDistrictById
     *
     * @return
     */
    public DataResult<Integer> deleteDistrictById(DeleteDistrictByIdRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_DELETEDISTRICTBYID, request, result.getClass());
        return result;
    }

    /**
     * addDistrict
     *
     * @return
     */
    public DataResult<Integer> addDistrict(AddDistrictRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_ADDDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * updateDistrict
     *
     * @return
     */
    public DataResult<Integer> updateDistrict(UpdateDistrictRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_UPDATEDISTRICT, request, result.getClass());
        return result;
    }


    /**
     * 处理新增、更新 Request
     * @param paramMap
     * @return
     */
    public UpdateDistrictRequest buildDistrictPoRequest(Map<String, String> paramMap) {
        UpdateDistrictRequest request = new UpdateDistrictRequest();
        DistrictPo districtPo = new DistrictPo();
        String districtID = paramMap.get("districtID");
        if (StringUtils.isEmpty(districtID)) {
            // 新增
            districtPo.setCreateTime(new Date());
        } else {
            // 更新
            districtPo.setDistrictID(Integer.valueOf(districtID));
            districtPo.setUpdateTime(new Date());
        }
        districtPo.setLongitudes(Float.valueOf(paramMap.get("longitudes")));
        districtPo.setLatitudes(Float.valueOf(paramMap.get("latitudes")));
        districtPo.setSequence(Integer.valueOf(paramMap.get("sequence")));
        districtPo.setShowInWeb(Boolean.valueOf(paramMap.get("showInWeb")));
        districtPo.setDistrictName(paramMap.get("districtName"));
        request.setModel(districtPo);
        return request;
    }


    /**
     * 地理片区
     * @return
     */
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(SearchBusinessZoneRequest request) {
        DataResult<PageInfo<BusinessZonePo>> result = new DataResult<PageInfo<BusinessZonePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_SEARCHBUSINESSZONE, request, result.getClass());
        return result;
    }

    /**
     * checkBusinessZoneName
     *
     * @return
     */
    public DataResult<Boolean> checkBusinessZoneName(CheckBusinessZoneNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_CHECKBUSINESSZONENAME, request, result.getClass());
        return result;
    }

    /**
     * addBusinessZone
     *
     * @return
     */
    public DataResult<Integer> addBusinessZone(AddBusinessZoneRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_ADDBUSINESSZONE, request, result.getClass());
        return result;
    }

    /**
     * deleteBusinessZone
     *
     * @return
     */
    public DataResult<Integer> deleteBusinessZone(DeleteBusinessZoneRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_DELETEBUSINESSZONE, request, result.getClass());
        return result;
    }

    /**
     * getBusinessZoneById
     *
     * @return
     */
    public DataResult<BusinessZonePo> getBusinessZoneById(GetBusinessZoneByIdRequest request) {
        DataResult<BusinessZonePo> result = new DataResult<BusinessZonePo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_GETBUSINESSZONEBYID, request, result.getClass());
        return result;
    }

    /**
     * updateBusinessZone
     *
     * @return
     */
    public DataResult<Integer> updateBusinessZone(UpdateBusinessZoneRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_UPDATEBUSINESSZONE, request, result.getClass());
        return result;
    }

    public DataResult<List<DistrictPo>> getAllDistrict(GetAllDistrictRequest request) {
        DataResult<List<DistrictPo>> result = new DataResult<List<DistrictPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_GETALLDISTRICT, request, result.getClass());
        return result;
    }

}
