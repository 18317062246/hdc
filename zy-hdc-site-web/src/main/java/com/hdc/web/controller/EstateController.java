package com.hdc.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
@RequestMapping("/EstateManage")
public class EstateController {
    @RequestMapping("/estate")
    public String EstateMgrHome(Model model) {
        model.addAttribute("urlRouteName","estatemanage");
        model.addAttribute("Title","楼盘管理");
        return "EstateManage/EstateMgrHome";
    }

    @RequestMapping("/test")
    public String test(Model model) {
        return "dictionaryManage/DictionaryParameters";
    }

    @RequestMapping("/estate-list")
    public String queryList(Model model) {
        return "dictionaryManage/DictionaryParameters";
    }
    

}
