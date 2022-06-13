package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.school.*;
import com.hdc.entity.po.school.SchoolAdmissionsPo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.web.service.RecycleBinService;
import com.hdc.web.service.SchoolService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/6/9 14:02
 */
@Controller
@RequestMapping("school")
public class SchoolController {
    @Autowired
    private SchoolService schoolService;
    @GetMapping("index")
    public String recycleBin(Model model){
        return "schoolManagements/index";

    }

    @GetMapping("schooladmissionsEdit")
    public ModelAndView schooladmissionsEdit(GetSchoolAdmissionsByIdRequest request){
        DataResult<SchoolAdmissionsPo> schoolAdmissionsById = schoolService.getSchoolAdmissionsById(request);
        ModelAndView modelAndView = new ModelAndView("schoolManagements/schooladmissionsEdit");
        modelAndView.addObject("data",schoolAdmissionsById.getResult());
        modelAndView.addObject("name","test111");
        return modelAndView;
    }
    @PostMapping("searchSchool")
    @ResponseBody
    public DataResult<PageInfo<SchoolPo>> searchSchool(@RequestBody SearchSchoolRequest request) {
        return schoolService.searchSchool(request);
    }


    /**
     * 根据学校id列表批量删除学校
     */
    @ApiOperation(value = "根据学校id列表批量删除学校")
    @PostMapping("batchDeleteSchool")
    @ResponseBody
    public DataResult<Boolean> batchDeleteSchool(@RequestBody BatchDeleteSchoolRequest request) {
        return schoolService.batchDeleteSchool(request);
    }


    /**
     * 根据SchoolID获取招生简章列表
     */
    @ApiOperation(value = "根据SchoolID获取招生简章列表")
    @PostMapping("searchSchoolAdmissions")
    @ResponseBody
    public DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(@RequestBody SearchSchoolAdmissionsRequest request) {
        return schoolService.searchSchoolAdmissions(request);
    }


    /**
     * 根据ID删除招生简章
     */
    @ApiOperation(value = "根据ID删除招生简章")
    @PostMapping("deleteSchoolAdmissions")
    @ResponseBody
    public DataResult<Boolean> deleteSchoolAdmissions(@RequestBody DeleteSchoolAdmissionsRequest request) {
        return schoolService.deleteSchoolAdmissions(request);
    }

    /**
     * 新增招生简章
     */
    @ApiOperation(value = "新增招生简章")
    @PostMapping("addSchoolAdmissions")
    @ResponseBody
    public DataResult<Boolean> addSchoolAdmissions(@RequestBody AddSchoolAdmissionsRequest request) {
        return schoolService.addSchoolAdmissions(request);
    }

    /**
     * 根据ID获取招生简章
     */
    @ApiOperation(value = "根据ID获取招生简章")
    @PostMapping("getSchoolAdmissionsById")
    @ResponseBody
    public DataResult<SchoolAdmissionsPo> getSchoolAdmissionsById(@RequestBody GetSchoolAdmissionsByIdRequest request) {
        return schoolService.getSchoolAdmissionsById(request);
    }

    /**
     * 更新招生简章
     */
    @ApiOperation(value = "更新招生简章")
    @PostMapping("updateSchoolAdmissions")
    @ResponseBody
    public DataResult<Boolean> updateSchoolAdmissions(@RequestBody UpdateSchoolAdmissionsRequest request)
    {
        return schoolService.updateSchoolAdmissions(request);
    }

}
