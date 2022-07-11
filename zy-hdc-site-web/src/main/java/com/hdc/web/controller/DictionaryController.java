package com.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.hdc.entity.dto.request.businessDistrict.*;
import com.hdc.entity.dto.request.businessZone.*;
import com.hdc.entity.dto.request.district.*;
import com.hdc.entity.dto.request.enumItem.*;
import com.hdc.entity.dto.request.gscope.*;
import com.hdc.entity.dto.request.line.*;
import com.hdc.entity.dto.request.station.*;
import com.hdc.entity.dto.request.store.*;
import com.hdc.entity.po.baseInfo.*;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.EnumPo;
import com.hdc.web.config.AppConfig;
import com.hdc.web.config.WebPageConfig;
import com.hdc.web.service.AuthorizedUserService;
import com.hdc.web.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@Controller
@RequestMapping("dictionarymanage")
public class DictionaryController {

    @Autowired
    private DictionaryService dictionaryService;

    @Resource
    private WebPageConfig webPageConfig;

    @Resource
    private AppConfig appConfig;

    @Resource
    private AuthorizedUserService authorizedUserService;

    @GetMapping("index")
    public String index(Model model) {
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.sys-dictionary.district.edit," +
                "hdc.sys-dictionary.district-type.edit," +
                "hdc.sys-dictionary.region.edit," +
                "hdc.sys-dictionary.centa-net-district.edit," +
                "hdc.sys-dictionary.geographical-plate.edit," +
                "hdc.sys-dictionary.geographical-route.edit," +
                "hdc.sys-dictionary.subway-station.edit," +
                "hdc.sys-dictionary.estate.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserService.verifyPermissions(verifyPermissionsRequest);
        SearchLineRequest searchLineRequest = new SearchLineRequest();
        DataResult<List<LinePo>> linePos = dictionaryService.searchLine(searchLineRequest);
        model.addAttribute("linePos", linePos.getResult());
        model.addAttribute("keyBoxState", webPageConfig.keyBoxState);
        model.addAttribute("verifyPermissions", JSON.toJSON(dataResult.getResult()));
        return "dictionaryManage/index";
    }

    @PostMapping("district/getAllBusinessDistrict")
    @ResponseBody
    public DataResult<List<BusinessDistrictPo>> getAllBusinessDistrict(@RequestBody GetAllBusinessDistrictRequest request) {
        return  dictionaryService.getAllBusinessDistrict(request);
    }

    @PostMapping("district/getAllDistrict")
    @ResponseBody
    public DataResult<List<DistrictPo>> getAllDistrict(@RequestBody GetAllDistrictRequest request) {
        return dictionaryService.getAllDistrict(request);
    }

    @PostMapping("district/searchDistrict")
    @ResponseBody
    public DataResult<PageInfo<DistrictPo>> searchDistrict(@RequestBody SearchDistrictRequest request){
        return dictionaryService.searchDistrict(request);
    }

    @PostMapping("district/getDisInfoById")
    @ResponseBody
    public DataResult<DistrictPo> getDisInfoById(@RequestBody GetDistrictByIdRequest request) {
        return dictionaryService.getDisInfoById(request);
    }

    @PostMapping("district/districtCheck")
    @ResponseBody
    public DataResult<Boolean> districtCheck(@RequestBody CheckDistrictNameRequest request) {
        return dictionaryService.districtCheck(request);
    }

    @PostMapping("district/deleteDistrictById")
    @ResponseBody
    public DataResult<Integer> deleteDistrictById(@RequestBody DeleteDistrictByIdRequest request) {
        return dictionaryService.deleteDistrictById(request);
    }

    @PostMapping("district/addDistrict")
    @ResponseBody
    public DataResult<Integer> addDistrict(@RequestBody AddDistrictRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return dictionaryService.addDistrict(request);
    }

    @PostMapping("district/updateDistrict")
    @ResponseBody
    public DataResult<Integer> updateDistrict(@RequestBody UpdateDistrictRequest request) {
        return dictionaryService.updateDistrict(request);
    }

    /**
     * 字典参数-地理片区
     *
     * @return
     */
    @GetMapping("regions")
    public String regions(Model model) {
        model.addAttribute("urlRouteName","dictionaryManage");
        model.addAttribute("Title","字典参数");
        GetAllBusinessDistrictRequest request = new GetAllBusinessDistrictRequest();
        request.setBusinessDistrictName("");
        DataResult<List<BusinessDistrictPo>> dataResult = dictionaryService.getAllBusinessDistrict(request);
        model.addAttribute("districtViewModel", dataResult.getResult());
        return "dictionaryManage/regions";
    }

    @PostMapping("regions/searchBusinessZone")
    @ResponseBody
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(@RequestBody SearchBusinessZoneRequest request) {
        return dictionaryService.searchBusinessZone(request);
    }

    @PostMapping("regions/checkBusinessZoneName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessZoneName(@RequestBody CheckBusinessZoneNameRequest request) {
        return dictionaryService.checkBusinessZoneName(request);
    }

    @PostMapping("regions/addBusinessZone")
    @ResponseBody
    public DataResult<Integer> addBusinessZone(@RequestBody AddBusinessZoneRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return dictionaryService.addBusinessZone(request);
    }

    @PostMapping("regions/deleteBusinessZone")
    @ResponseBody
    public DataResult<Integer> deleteBusinessZone(@RequestBody DeleteBusinessZoneRequest request) {
        return dictionaryService.deleteBusinessZone(request);
    }

    @PostMapping("regions/getBusinessZoneById")
    @ResponseBody
    public DataResult<BusinessZonePo> getBusinessZoneById(@RequestBody GetBusinessZoneByIdRequest request) {
        return dictionaryService.getBusinessZoneById(request);
    }

    @PostMapping("regions/updateBusinessZone")
    @ResponseBody
    public DataResult<Integer> updateBusinessZone(@RequestBody UpdateBusinessZoneRequest request) {
        return dictionaryService.updateBusinessZone(request);
    }

    /**
     * 字典参数-板块
     *
     * @return
     */
    @GetMapping("block")
    public String block(Model model) {
        model.addAttribute("urlRouteName","dictionaryManage");
        GetAllDistrictRequest request = new GetAllDistrictRequest();
        request.setDistrictNameMatch("");
        DataResult<List<DistrictPo>> dataResult = dictionaryService.getAllDistrict(request);
        model.addAttribute("districtViewModel", dataResult.getResult());
        return "dictionaryManage/gScope";
    }

    @PostMapping("block/addGScope")
    @ResponseBody
    public DataResult<Integer> addGScope(@RequestBody AddGscopeRequest request) {
        return dictionaryService.addGScope(request);
    }

    @PostMapping("block/checkGScopeName")
    @ResponseBody
    public DataResult<Boolean> checkGScopeName(@RequestBody CheckGscopeNameRequest request) {
        return dictionaryService.checkGScopeName(request);
    }

    @PostMapping("block/deleteGScopeById")
    @ResponseBody
    public DataResult<Integer> deleteGScopeById(@RequestBody DeleteGscopeByIdRequest request) {
        return dictionaryService.deleteGScopeById(request);
    }

    @PostMapping("block/getGScopeById")
    @ResponseBody
    public DataResult<GscopePo> getGScopeById(@RequestBody GetGscopeByIdRequest request) {
        return dictionaryService.getGScopeById(request);
    }

    @PostMapping("block/searchGScope")
    @ResponseBody
    public DataResult<PageInfo<GscopePo>> searchGScope(@RequestBody SearchGscopeRequest request) {
        return dictionaryService.searchGScope(request);
    }

    @PostMapping("block/updateGScope")
    @ResponseBody
    public DataResult<Integer> updateGScope(@RequestBody UpdateGscopeRequest request) {
        return dictionaryService.updateGScope(request);
    }

    @PostMapping("block/getGScopeByDistrictId")
    @ResponseBody
    public DataResult<List<GscopePo>> getGScopeByDistrictId(@RequestBody GetGscopeByDistrictIdRequest request) {
        return dictionaryService.getGScopeByDistrictId(request);
    }

    /**
     * 字典参数-地铁线路
     *
     * @return
     */
    @GetMapping("line")
    public String line(Model model) {
        model.addAttribute("urlRouteName","dictionaryManage");
        return "dictionaryManage/line";
    }

    @PostMapping("line/searchLine")
    @ResponseBody
    public DataResult<List<LinePo>> searchLine(@RequestBody SearchLineRequest request) {
        return dictionaryService.searchLine(request);
    }

    @PostMapping("line/addLine")
    @ResponseBody
    public DataResult<Integer> addLine(@RequestBody AddLineRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return dictionaryService.addLine(request);
    }

    @PostMapping("line/batchDeleteLine")
    @ResponseBody
    public DataResult<Integer> batchDeleteLine(@RequestBody BatchDeleteLineRequest request) {
        return dictionaryService.batchDeleteLine(request);
    }

    @PostMapping("line/checkLineName")
    @ResponseBody
    public DataResult<Boolean> checkLineName(@RequestBody CheckLineNameRequest request) {
        return dictionaryService.checkLineName(request);
    }

    @PostMapping("line/getLineById")
    @ResponseBody
    public DataResult<LinePo> getLineById(@RequestBody GetLineByIdRequest request) {
        return dictionaryService.getLineById(request);
    }

    @PostMapping("line/updateLine")
    @ResponseBody
    public DataResult<Integer> updateLine(@RequestBody UpdateLineRequest request) {
        return dictionaryService.updateLine(request);
    }

    /**
     * 字典参数-地铁站点
     *
     * @return
     */
    @GetMapping("station")
    public String station(Model model) {
        model.addAttribute("urlRouteName","dictionaryManage");
        GetAllDistrictRequest request = new GetAllDistrictRequest();
        request.setDistrictNameMatch("");
        DataResult<List<DistrictPo>> dataResult = dictionaryService.getAllDistrict(request);
        model.addAttribute("districtViewModel", dataResult.getResult());
        SearchLineRequest searchLineRequest = new SearchLineRequest();
        DataResult<List<LinePo>> linePos = dictionaryService.searchLine(searchLineRequest);
        model.addAttribute("linePos", linePos.getResult());
        return "dictionaryManage/station";
    }

    @PostMapping("station/searchStation")
    @ResponseBody
    public DataResult<PageInfo<StationPo>> searchStation(@RequestBody SearchStationRequest request) {
        return dictionaryService.searchStation(request);
    }

    @PostMapping("station/addStation")
    @ResponseBody
    public DataResult<Integer> addStation(@RequestBody AddStationRequest request) {
        return dictionaryService.addStation(request);
    }

    @PostMapping("station/batchDeleteStation")
    @ResponseBody
    public DataResult<Integer> batchDeleteStation(@RequestBody BatchDeleteStationRequest request) {
        return dictionaryService.batchDeleteStation(request);
    }

    @PostMapping("station/checkStationName")
    @ResponseBody
    public DataResult<Boolean> checkStationName(@RequestBody CheckStationNameRequest request) {
        return dictionaryService.checkStationName(request);
    }

    @PostMapping("station/getStationById")
    @ResponseBody
    public DataResult<StationPo> getStationById(@RequestBody GetStationByIdRequest request) {
        return dictionaryService.getStationById(request);
    }

    @PostMapping("station/updateStation")
    @ResponseBody
    public DataResult<Integer> updateStation(@RequestBody UpdateStationRequest request) {
        return dictionaryService.updateStation(request);
    }

    /**
     * 字典参数-门店
     *
     * @return
     */
    @GetMapping("store")
    public String store(Model model) {
        model.addAttribute("urlRouteName","dictionaryManage");
        GetAllDistrictRequest request = new GetAllDistrictRequest();
        request.setDistrictNameMatch("");
        DataResult<List<DistrictPo>> dataResult = dictionaryService.getAllDistrict(request);
        model.addAttribute("districtViewModel", dataResult.getResult());
        model.addAttribute("keyBoxState", webPageConfig.keyBoxState);
        return "dictionaryManage/store";
    }

    @PostMapping("store/searchStore")
    @ResponseBody
    public DataResult<PageInfo<StorePo>> searchStore(@RequestBody SearchStoreRequest request) {
        return dictionaryService.searchStore(request);
    }

    @PostMapping("store/addStore")
    @ResponseBody
    public DataResult<Integer> addStore(@RequestBody AddStoreRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return dictionaryService.addStore(request);
    }

    @PostMapping("store/deleteStore")
    @ResponseBody
    public DataResult<Integer> deleteStore(@RequestBody DeleteStoreRequest request) {
        return dictionaryService.deleteStore(request);
    }

    @PostMapping("store/checkStoreName")
    @ResponseBody
    public DataResult<Boolean> checkStoreName(@RequestBody CheckStoreNameRequest request) {
        return dictionaryService.checkStoreName(request);
    }

    @PostMapping("store/getStoreById")
    @ResponseBody
    public DataResult<StorePo> getStoreById(@RequestBody GetStoreByIdRequest request) {
        return dictionaryService.getStoreById(request);
    }

    @PostMapping("store/updateStore")
    @ResponseBody
    public DataResult<Integer> updateStore(@RequestBody UpdateStoreRequest request) {
        return dictionaryService.updateStore(request);
    }

    /**
     * 字典参数-楼盘基本信息
     *
     * @return
     */
    @GetMapping("baseInfo")
    public String baseInfo(Model model) {
        model.addAttribute("urlRouteName","dictionaryManage");
        return "dictionaryManage/baseInfo";
    }

    /**
     * 字典参数-业务行政区
     *
     * @return
     */
    @GetMapping("businessDistrict")
    public String businessDistrict(Model model) {
        model.addAttribute("urlRouteName","dictionaryManage");
        return "dictionaryManage/businessDistrict";
    }

    @PostMapping("businessDistrict/searchBusinessDistrict")
    @ResponseBody
    public DataResult<PageInfo<BusinessDistrictPo>> searchBusinessDistrict(@RequestBody SearchBusinessDistrictRequest request) {
        return dictionaryService.searchBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/addBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> addBusinessDistrict(@RequestBody AddBusinessDistrictRequest request) {
        request.getModel().setCityID(appConfig.getCityInfoId());
        return dictionaryService.addBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/deleteBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> deleteBusinessDistrict(@RequestBody DeleteBusinessDistrictRequest request) {
        return dictionaryService.deleteBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/checkBusinessDistrictName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessDistrictName(@RequestBody CheckBusinessDistrictNameRequest request) {
        return dictionaryService.checkBusinessDistrictName(request);
    }

    @PostMapping("businessDistrict/updateBusinessDistrict")
    @ResponseBody
    public DataResult<Boolean> updateBusinessDistrict(@RequestBody UpdateBusinessDistrictRequest request) {
        return dictionaryService.updateBusinessDistrict(request);
    }

    @PostMapping("businessDistrict/getBusinessDistrictById")
    @ResponseBody
    public DataResult<BusinessDistrictPo> getBusinessDistrictById(@RequestBody GetBusinessDistrictByIdRequest request) {
        return dictionaryService.getBusinessDistrictById(request);
    }

    @PostMapping("enum/searchEnum")
    @ResponseBody
    public DataResult<List<EnumPo>> searchEnum(@RequestBody SearchEnumRequest request) {
        return dictionaryService.searchEnum(request);
    }

    @PostMapping("enum/searchEnumItem")
    @ResponseBody
    public DataResult<List<EnumItemPo>> searchEnumItem(@RequestBody SearchEnumItemRequest request) {
        return dictionaryService.searchEnumItem(request);
    }

    @PostMapping("enum/batchAddEnumItem")
    @ResponseBody
    public DataResult<Boolean> batchAddEnumItem(@RequestBody BatchAddEnumItemRequest request) {
        return dictionaryService.batchAddEnumItem(request);
    }

    @PostMapping("enum/batchDeleteAndUpdateEnumItem")
    @ResponseBody
    public DataResult<Boolean> batchDeleteAndUpdateEnumItem(@RequestBody BatchDeleteAndUpdateEnumItemRequest request) {
        return dictionaryService.batchDeleteAndUpdateEnumItem(request);
    }

    @PostMapping("enum/checkEnumItemName")
    @ResponseBody
    public DataResult<Boolean> checkEnumItemName(@RequestBody CheckEnumItemNameRequest request) {
        return dictionaryService.checkEnumItemName(request);
    }


}
