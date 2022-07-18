package com.hdc.web.controller;

import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.businessDistrict.SearchBusinessDistrictRequest;
import com.hdc.entity.dto.request.businessZone.SearchBusinessZoneRequest;
import com.hdc.entity.dto.request.district.SearchDistrictRequest;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.gscope.SearchGscopeRequest;
import com.hdc.entity.vo.*;
import com.hdc.web.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("dictionary")
public class DictController {

    @Autowired
    private DictionaryService dictionaryService;


    @PostMapping("/city/list")
    @ResponseBody
    public PagingResult<CityView> queryCityList(){
        PagingResult<CityView> cities= dictionaryService.queryCities();
        return cities;
    }

    /**
     * 行政区
     * @param request
     * @return
     */
    @PostMapping("/district/list")
    @ResponseBody
    public PagingResult<DistrictView> queryDistrictList(@RequestBody SearchDistrictRequest request){
        PagingResult<DistrictView> districts= dictionaryService.queryDistricts(request);
        return districts;
    }

    /**
     * 板块
     * @param request
     * @return
     */
    @PostMapping("/gscope/list")
    @ResponseBody
    public PagingResult<GscopeView> queryGscopeList(@RequestBody SearchGscopeRequest request){
        PagingResult<GscopeView> gscopes= dictionaryService.queryGscopes(request);
        return gscopes;
    }

    /**
     * 住宅战区
     * @param request
     * @return
     */
    @PostMapping("/webDistrict/list")
    @ResponseBody
    public PagingResult<DistrictView> queryWebDistrictList(@RequestBody SearchBusinessDistrictRequest request){
        PagingResult<DistrictView> districts= dictionaryService.queryWebDistricts(request);
        return districts;
    }

    /**
     * 住宅片区
     * @param
     * @return
     */
    @PostMapping("/businessZone/list")
    @ResponseBody
    public PagingResult<BusinessZoneView> queryBusinessZoneList(@RequestBody SearchBusinessZoneRequest request){
        PagingResult<BusinessZoneView> businessZones= dictionaryService.queryBusinessZones(request);
        return businessZones;
    }



    @PostMapping("/enumitem/list")
    @ResponseBody
    public PagingResult<EnumItemView> queryPropertyUsageList(@RequestBody SearchEnumItemRequest request){
        PagingResult<EnumItemView> pagingResults= dictionaryService.queryEnumItems(request);
        return pagingResults;
    }

}
