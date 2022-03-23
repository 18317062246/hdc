package com.hdc.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/estateframe")
public class EstateFrameController {
    @RequestMapping("/manage/list")
    public String queryManagelist(Model output) {
        output.addAttribute("Title","楼盘框架列表");
        return "estateframe/managelist";
    }
}
