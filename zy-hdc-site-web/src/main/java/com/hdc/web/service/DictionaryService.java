package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.businessZone.*;
import com.hdc.entity.dto.request.district.*;
import com.hdc.entity.dto.request.gscope.*;
import com.hdc.entity.dto.request.line.*;
import com.hdc.entity.dto.request.station.*;
import com.hdc.entity.po.baseInfo.*;
import com.hdc.entity.vo.*;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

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

    public DataResult<List<GscopePo>> getGScopeByDistrictId(GetGscopeByDistrictIdRequest request) {
        DataResult<List<GscopePo>> result = new DataResult<List<GscopePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_GETGSCOPEBYDISTRICTID, request, result.getClass());
        return result;
    }

    /**
     * searchLine
     *
     * @return
     */
    public DataResult<List<LinePo>> searchLine(SearchLineRequest request) {
        DataResult<List<LinePo>> result = new DataResult<List<LinePo>>();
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

    /**
     * searchStation
     *
     * @return
     */
    public DataResult<PageInfo<StationPo>> searchStation(SearchStationRequest request) {
        DataResult<PageInfo<StationPo>> result = new DataResult<PageInfo<StationPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_SEARCHSTATION, request, result.getClass());
        return result;
    }

    /**
     * addStation
     *
     * @return
     */
    public DataResult<Integer> addStation(AddStationRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_ADDSTATION, request, result.getClass());
        return result;
    }

    /**
     * batchDeleteStation
     *
     * @return
     */
    public DataResult<Integer> batchDeleteStation(BatchDeleteStationRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_BATCHDELETESTATION, request, result.getClass());
        return result;
    }

    /**
     * checkStationName
     *
     * @return
     */
    public DataResult<Boolean> checkStationName(CheckStationNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_CHECKSTATIONNAME, request, result.getClass());
        return result;
    }

    /**
     * getStationById
     *
     * @return
     */
    public DataResult<StationPo> getStationById(GetStationByIdRequest request) {
        DataResult<StationPo> result = new DataResult<StationPo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_GETSTATIONBYID, request, result.getClass());
        return result;
    }

    /**
     * updateStation
     *
     * @return
     */
    public DataResult<Integer> updateStation(UpdateStationRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_UPDATESTATION, request, result.getClass());
        return result;
    }

    public PagingResult<CityView> queryCities() {
        List<CityView> cityViews=new ArrayList<>();
        cityViews.add(new CityView(1, "上海"));
        cityViews.add(new CityView(2, "北京"));
        if (true) {
            PagingResult<CityView> pagingResult = new PagingResult<>();
            pagingResult.setData(cityViews);
            return pagingResult;
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<CityView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    /**
     * 行政区
     *
     * @return
     */
    public PagingResult<DistrictView> queryDistricts(String cityID) {
        List<DistrictView> districtViews = new ArrayList<>();
        districtViews.add(new DistrictView(1, "杨浦区"));
        districtViews.add(new DistrictView(2, "虹口区"));
        if (true) {
            PagingResult<DistrictView> pagingResult = new PagingResult<>();
            pagingResult.setData(districtViews);
            return pagingResult;
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<DistrictView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    /**
     * 官网城区
     * @param cityID
     * @return
     */
    public PagingResult<DistrictView> queryWebDistricts(String cityID) {
        List<DistrictView> districtViews = new ArrayList<>();
        districtViews.add(new DistrictView(1, "杨浦区"));
        districtViews.add(new DistrictView(2, "虹口区"));
        if (true) {
            PagingResult<DistrictView> pagingResult = new PagingResult<>();
            pagingResult.setData(districtViews);
            return pagingResult;
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<DistrictView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    /**
     * 地理片区
     *
     * @return
     */
    public PagingResult<BusinessZoneView> queryBusinessZones(String districtID) {
        List<BusinessZoneView> businessZoneViews = new ArrayList<>();
        businessZoneViews.add(new BusinessZoneView(1, "世博园片区1"));
        businessZoneViews.add(new BusinessZoneView(2, "世博园片区2"));
        if (true) {
            PagingResult<BusinessZoneView> pagingResult = new PagingResult<>();
            pagingResult.setData(businessZoneViews);
            return pagingResult;
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<BusinessZoneView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    /**
     * 板块
     *
     * @return
     */
    public PagingResult<GscopeView> queryGscopes(String districtID) {
        List<GscopeView> gscopeViews = new ArrayList<>();
        gscopeViews.add(new GscopeView(1, "新闸路板块1"));
        gscopeViews.add(new GscopeView(2, "新闸路板块2"));
        if (true) {
            PagingResult<GscopeView> pagingResult = new PagingResult<>();
            pagingResult.setData(gscopeViews);
            return pagingResult;
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<GscopeView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

    /**
     * 物业类型
     * @return
     */
    public PagingResult<PropertyUsageView> queryPropertyUsages() {
        List<PropertyUsageView> propertyUsageViews = new ArrayList<>();
        propertyUsageViews.add(new PropertyUsageView(1, "物业类型1"));
        propertyUsageViews.add(new PropertyUsageView(2, "物业类型2"));
        if (true) {
            PagingResult<PropertyUsageView> pagingResult = new PagingResult<>();
            pagingResult.setData(propertyUsageViews);
            return pagingResult;
        }
        HashMap<String, String> paramMap = new HashMap<>();
        PagingResult<PropertyUsageView> result = new PagingResult<>();
        result = restTemplateUtils.post("", paramMap, result.getClass());
        return result;
    }

}
