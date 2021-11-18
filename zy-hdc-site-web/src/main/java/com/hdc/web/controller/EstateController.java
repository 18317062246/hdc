package com.hdc.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class EstateController {
    @RequestMapping("/EstateManage/estate")
    public String EstateMgrHome(Model model) {
        model.addAttribute("urlRouteName","estatemanage");
        model.addAttribute("Title","楼盘管理");
        return "EstateManage/EstateMgrHome";
    }
}
