package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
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
     * 查詢訂閱數據列表
     *
     * @return 返回訂閱數據列表
     */
    @GetMapping("district")
    public String index(Model model) {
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

}
