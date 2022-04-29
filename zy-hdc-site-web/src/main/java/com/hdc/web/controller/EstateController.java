package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.web.service.EstateService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author wbluokang
 */
@Controller
@RequestMapping("estateManage")
public class EstateController {

    @Resource
    private EstateService estateService;

    @GetMapping("index")
    public String index() {
        return "houseManage/index";
    }

    @PostMapping("searchEstate")
    @ResponseBody
    public DataResult<PageInfo<EstatePo>> searchEstate(@RequestBody SearchEstateRequest request) {
        return estateService.searchEstate(request);
    }

}
