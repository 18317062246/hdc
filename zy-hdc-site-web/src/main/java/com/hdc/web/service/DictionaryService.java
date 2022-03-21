package com.hdc.web.service;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.vo.BusinessZoneView;
import com.hdc.entity.vo.CityView;
import com.hdc.entity.vo.DistrictView;
import com.hdc.entity.vo.GscopeView;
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
}
