package com.hdc.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/6/9 14:02
 */
@Controller
@RequestMapping("school")
public class SchoolController {

    @GetMapping("index")
    public String recycleBin(Model model){
        return "schoolManagements/index";

    }
}
