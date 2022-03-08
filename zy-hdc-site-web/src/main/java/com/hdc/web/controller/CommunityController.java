package com.hdc.web.controller;

import com.hdc.entity.vo.DistrictViewModel;
import com.hdc.web.service.DictionaryService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/community")
public class CommunityController {

    @Autowired
    private DictionaryService dictionaryService;

    @RequestMapping("/managelist")
    public String list(Map<String,Object> output) {

        List<DistrictViewModel>  districtViewModels= dictionaryService.queryDistricts();




        output.put("districts",districtViewModels);




        return "community/managelist";
    }
}
