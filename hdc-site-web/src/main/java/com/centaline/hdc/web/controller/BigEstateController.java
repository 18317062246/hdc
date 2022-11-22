package com.centaline.hdc.web.controller;


import com.centaline.hdc.web.config.AppConfig;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;


@Controller
@RequestMapping("/bigestate")
public class BigEstateController {

    @Resource
    private AppConfig appConfig;


    /**
     * 大盘列表
     * @param output
     * @return
     */
    @RequestMapping("/manage/list")
    public String managelist(Model output) {
        output.addAttribute("Title","大盘列表");
        output.addAttribute("cityValue", appConfig.getCityInfoId());
        return "bigestate/managelist";
    }


    /**
     * 新增编辑大盘
     * @param output
     * @param estateID
     * @return
     */
    @RequestMapping("/manage/edit")
    public String manageEdit(Model output,Integer estateID) {
        output.addAttribute("Title",estateID==null?"大盘新增":"大盘编辑");
        output.addAttribute("cityValue", appConfig.getCityInfoId());
        return "bigestate/manageedit";
    }



}
