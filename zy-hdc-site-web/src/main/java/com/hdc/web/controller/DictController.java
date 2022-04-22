package com.hdc.web.controller;

import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.vo.*;
import com.hdc.web.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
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

    @PostMapping("/propertyusage/list")
    @ResponseBody
    public PagingResult<PropertyUsageView> queryPropertyUsageList(){
        PagingResult<PropertyUsageView> pagingResults= dictionaryService.queryPropertyUsages();
        return pagingResults;
    }

    @PostMapping("/housemodeltype/list")
    @ResponseBody
    public PagingResult<HouseModelTypeView> queryHouseModelTypeList(){
        PagingResult<HouseModelTypeView> pagingResults= dictionaryService.queryHouseModelTypeList();
        return pagingResults;
    }

    @PostMapping("/roomtype/list")
    @ResponseBody
    public PagingResult<RoomTypeView> queryRoomTypeList(){
        PagingResult<RoomTypeView> pagingResults= dictionaryService.queryRoomTypeList();
        return pagingResults;
    }

    @PostMapping("/housemodel/info/list")
    @ResponseBody
    public PagingResult<HouseModelInfoView> queryHouseModelInfoList(String houseModelType,String roomtype){
        PagingResult<HouseModelInfoView> pagingResults= dictionaryService.queryHouseModelInfoList(houseModelType,roomtype);
        return pagingResults;
    }
}
