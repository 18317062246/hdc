package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.businessZone.*;
import com.hdc.entity.dto.request.district.*;
import com.hdc.entity.dto.request.gscope.*;
import com.hdc.entity.dto.request.line.*;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.po.baseInfo.GscopePo;
import com.hdc.entity.po.baseInfo.LinePo;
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

    /**
     * addGScope
     *
     * @return
     */
    public DataResult<Integer> addGScope(AddGscopeRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_ADDGSCOPE, request, result.getClass());
        return result;
    }

    /**
     * checkGScopeName
     *
     * @return
     */
    public DataResult<Boolean> checkGScopeName(CheckGscopeNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_CHECKGSCOPENAME, request, result.getClass());
        return result;
    }

    /**
     * deleteGScopeById
     *
     * @return
     */
    public DataResult<Integer> deleteGScopeById(DeleteGscopeByIdRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_DELETEGSCOPEBYID, request, result.getClass());
        return result;
    }

    /**
     * getGScopeById
     *
     * @return
     */
    public DataResult<GscopePo> getGScopeById(GetGscopeByIdRequest request) {
        DataResult<GscopePo> result = new DataResult<GscopePo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_GETGSCOPEBYID, request, result.getClass());
        return result;
    }

    /**
     * searchGScope
     *
     * @return
     */
    public DataResult<PageInfo<GscopePo>> searchGScope(SearchGscopeRequest request) {
        DataResult<PageInfo<GscopePo>> result = new DataResult<PageInfo<GscopePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_SEARCHGSCOPE, request, result.getClass());
        return result;
    }

    /**
     * updateGScope
     *
     * @return
     */
    public DataResult<Integer> updateGScope(UpdateGscopeRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_UPDATEGSCOPE, request, result.getClass());
        return result;
    }


    /**
     * searchLine
     *
     * @return
     */
    public DataResult<PageInfo<LinePo>> searchLine(SearchLineRequest request) {
        DataResult<PageInfo<LinePo>> result = new DataResult<PageInfo<LinePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_LINE_SEARCHLINE, request, result.getClass());
        return result;
    }

    /**
     * addLine
     *
     * @return
     */
    public DataResult<Integer> addLine(AddLineRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_LINE_ADDLINE, request, result.getClass());
        return result;
    }

    /**
     * batchDeleteLine
     *
     * @return
     */
    public DataResult<Integer> batchDeleteLine(BatchDeleteLineRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_LINE_BATCHDELETELINE, request, result.getClass());
        return result;
    }

    /**
     * checkLineName
     *
     * @return
     */
    public DataResult<Boolean> checkLineName(CheckLineNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_LINE_CHECKLINENAME, request, result.getClass());
        return result;
    }

    /**
     * getLineById
     *
     * @return
     */
    public DataResult<LinePo> getLineById(GetLineByIdRequest request) {
        DataResult<LinePo> result = new DataResult<LinePo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_LINE_GETLINEBYID, request, result.getClass());
        return result;
    }

    /**
     * updateLine
     *
     * @return
     */
    public DataResult<Integer> updateLine(UpdateLineRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_LINE_UPDATELINE, request, result.getClass());
        return result;
    }

}
