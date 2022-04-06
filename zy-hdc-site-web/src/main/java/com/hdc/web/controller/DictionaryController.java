package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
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
import com.hdc.web.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("dictionaryList")
public class DictionaryController {

    @Autowired
    private DictionaryService dictionaryService;

    /**
     * 字典参数-官网行政区
     *
     * @return
     */
    @GetMapping("district")
    public String district(Model model) {
        model.addAttribute("urlRouteName","dictionaryList");
        model.addAttribute("Title","字典参数");
        return "dictionaryManage/dictionaryParameters";
    }

    @PostMapping("district/searchDistrict")
    @ResponseBody
    public DataResult<PageInfo<DistrictPo>> searchDistrict(@RequestBody SearchDistrictRequest request){
        return dictionaryService.searchDistrict(request);
    }

    @PostMapping("district/getDisInfoById")
    @ResponseBody
    public DataResult<DistrictView> getDisInfoById(@RequestBody GetDistrictByIdRequest request) {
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
        model.addAttribute("urlRouteName","dictionaryList");
        model.addAttribute("Title","字典参数");
        GetAllDistrictRequest request = new GetAllDistrictRequest();
        request.setDistrictNameMatch("");
        DataResult<List<DistrictPo>> dataResult = dictionaryService.getAllDistrict(request);
        model.addAttribute("districtViewModel", dataResult.getResult());
        return "dictionaryManage/businessZone";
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
        model.addAttribute("urlRouteName","dictionaryList");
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

    /**
     * 字典参数-地铁线路
     *
     * @return
     */
    @GetMapping("line")
    public String line(Model model) {
        model.addAttribute("urlRouteName","dictionaryList");
        return "dictionaryManage/line";
    }

    @PostMapping("line/searchLine")
    @ResponseBody
    public DataResult<PageInfo<LinePo>> searchLine(@RequestBody SearchLineRequest request) {
        return dictionaryService.searchLine(request);
    }

    @PostMapping("line/addLine")
    @ResponseBody
    public DataResult<Integer> addLine(@RequestBody AddLineRequest request) {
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
        model.addAttribute("urlRouteName","dictionaryList");
        return "dictionaryManage/station";
    }

    /**
     * 字典参数-门店
     *
     * @return
     */
    @GetMapping("store")
    public String store(Model model) {
        model.addAttribute("urlRouteName","dictionaryList");
        return "dictionaryManage/store";
    }

    /**
     * 字典参数-楼盘基本信息
     *
     * @return
     */
    @GetMapping("baseInfo")
    public String baseInfo(Model model) {
        model.addAttribute("urlRouteName","dictionaryList");
        return "dictionaryManage/baseInfo";
    }
}
