package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.vo.BusinessZoneView;
import com.hdc.entity.vo.CityView;
import com.hdc.entity.vo.DistrictView;
import com.hdc.entity.vo.GscopeView;
import com.hdc.web.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/dictionary")
public class DictionaryController {

    @Autowired
    private DictionaryService dictionaryService;


    @PostMapping("/city/list")
    @ResponseBody
    public PagingResult<CityView> queryCityList(String cityID){
        PagingResult<CityView> cities= dictionaryService.queryCities();
        return cities;
    }

    @PostMapping("/district/list")
    @ResponseBody
    public PagingResult<DistrictView> queryDistrictList(String cityID){
        PagingResult<DistrictView> districts= dictionaryService.queryDistricts("cityID");
        return districts;
    }

    @PostMapping("/webDistrict/list")
    @ResponseBody
    public PagingResult<DistrictView> queryWebDistrictList(String cityID){
        PagingResult<DistrictView> districts= dictionaryService.queryWebDistricts("cityID");
        return districts;
    }

    @PostMapping("/businessZone/list")
    @ResponseBody
    public PagingResult<BusinessZoneView> queryBusinessZoneList(String distinctID){
        PagingResult<BusinessZoneView> businessZones= dictionaryService.queryBusinessZones("distinctID");
        return businessZones;
    }

    @PostMapping("/gscope/list")
    @ResponseBody
    public PagingResult<GscopeView> queryGscopeList(String distinctID){
        PagingResult<GscopeView> gscopes= dictionaryService.queryGscopes("distinctID");
        return gscopes;
    }
}
