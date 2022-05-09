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

    @PostMapping("/district/list")
    @ResponseBody
    public PagingResult<DistrictView> queryDistrictList(@RequestBody SearchDistrictRequest request){
        PagingResult<DistrictView> districts= dictionaryService.queryDistricts(request);
        return districts;
    }

    @PostMapping("/webDistrict/list")
    @ResponseBody
    public PagingResult<DistrictView> queryWebDistrictList(@RequestBody SearchBusinessDistrictRequest request){
        PagingResult<DistrictView> districts= dictionaryService.queryWebDistricts(request);
        return districts;
    }

    /**
     * 地理片区
     * @param
     * @return
     */
    @PostMapping("/businessZone/list")
    @ResponseBody
    public PagingResult<BusinessZoneView> queryBusinessZoneList(@RequestBody SearchBusinessZoneRequest request){
        PagingResult<BusinessZoneView> businessZones= dictionaryService.queryBusinessZones(request);
        return businessZones;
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

    @PostMapping("/propertyusage/list")
    @ResponseBody
    public PagingResult<PropertyUsageView> queryPropertyUsageList(@RequestBody SearchEnumItemRequest request){
        PagingResult<PropertyUsageView> pagingResults= dictionaryService.queryPropertyUsages(request);
        return pagingResults;
    }

    @PostMapping("/housemodeltype/list")
    @ResponseBody
    public PagingResult<HouseModelTypeView> queryHouseModelTypeList(@RequestBody SearchEnumItemRequest request){
        PagingResult<HouseModelTypeView> pagingResults= dictionaryService.queryHouseModelTypeList(request);
        return pagingResults;
    }

    @PostMapping("/roomtype/list")
    @ResponseBody
    public PagingResult<RoomTypeView> queryRoomTypeList(@RequestBody SearchEnumItemRequest request){
        PagingResult<RoomTypeView> pagingResults= dictionaryService.queryRoomTypeList(request);
        return pagingResults;
    }

    @PostMapping("/housemodel/info/list")
    @ResponseBody
    public PagingResult<HouseModelInfoView> queryHouseModelInfoList(String houseModelType,String roomtype){
        PagingResult<HouseModelInfoView> pagingResults= dictionaryService.queryHouseModelInfoList(houseModelType,roomtype);
        return pagingResults;
    }
}
