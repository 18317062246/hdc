package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.businessZone.AddBusinessZoneRequest;
import com.hdc.entity.dto.request.businessZone.CheckBusinessZoneNameRequest;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.vo.BusinessZoneView;
import com.hdc.entity.vo.CityView;
import com.hdc.entity.vo.DistrictView;
import com.hdc.entity.vo.GscopeView;
import com.hdc.web.service.DictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    @PostMapping("district/list")
    @ResponseBody
    public DataResult<PageInfo<DistrictPo>> queryDistrictList(@RequestParam Map<String, String> paramMap){
        return dictionaryService.queryDistricts(paramMap);
    }

    @PostMapping("district/getDisInfoById")
    @ResponseBody
    public DataResult<DistrictView> getDisInfoById(@RequestParam Map<String, String> paramMap) {
        return dictionaryService.getDisInfoById(paramMap);
    }

    @PostMapping("district/districtCheck")
    @ResponseBody
    public DataResult<Boolean> districtCheck(@RequestParam Map<String, String> paramMap) {
        return dictionaryService.districtCheck(paramMap);
    }

    @PostMapping("district/deleteDistrictById")
    @ResponseBody
    public DataResult<Integer> deleteDistrictById(@RequestParam Map<String, String> paramMap) {
        return dictionaryService.deleteDistrictById(paramMap);
    }

    @PostMapping("district/addDistrict")
    @ResponseBody
    public DataResult<Integer> addDistrict(@RequestParam Map<String, String> paramMap) {
        return dictionaryService.addDistrict(paramMap);
    }

    @PostMapping("district/updateDistrict")
    @ResponseBody
    public DataResult<Integer> updateDistrict(@RequestParam Map<String, String> paramMap) {
        return dictionaryService.updateDistrict(paramMap);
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
        return "dictionaryManage/businessZone";
    }

    @PostMapping("regions/list")
    @ResponseBody
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(@RequestParam Map<String, String> paramMap) {
        return dictionaryService.searchBusinessZone(paramMap);
    }

    @PostMapping("regions/checkBusinessZoneName")
    @ResponseBody
    public DataResult<Boolean> checkBusinessZoneName(@RequestParam Map<String, String> paramMap) {
        return dictionaryService.checkBusinessZoneName(paramMap);
    }

    @PostMapping("regions/addBusinessZone")
    @ResponseBody
    public DataResult<Integer> addBusinessZone(@RequestBody AddBusinessZoneRequest request) {
        return dictionaryService.addBusinessZone(request);
    }
}
