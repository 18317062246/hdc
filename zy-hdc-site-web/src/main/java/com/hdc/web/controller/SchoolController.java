package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.school.*;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.school.SchoolAdmissionsPo;
import com.hdc.entity.po.school.SchoolImagePo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.web.config.AppConfig;
import com.hdc.web.service.RecycleBinService;
import com.hdc.web.service.SchoolService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.jws.WebParam;
import java.io.IOException;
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
    @Autowired
    private AppConfig appConfig;
    @GetMapping("index")
    public String recycleBin(Model model){
        return "schoolManagements/index";

    }

    @GetMapping("schooladmissionsEdit")
    public ModelAndView schooladmissionsEdit(GetSchoolAdmissionsByIdRequest request,String type,String schoolID){
        ModelAndView modelAndView = new ModelAndView("schoolManagements/schooladmissionsEdit");
        modelAndView.addObject("type",type);
        GetSchoolByIdRequest getSchoolByIdRequest = new GetSchoolByIdRequest();
        getSchoolByIdRequest.setSchoolId(Integer.valueOf(schoolID));
        DataResult<SchoolPo> schoolById = schoolService.getSchoolById(getSchoolByIdRequest);
        modelAndView.addObject("school",schoolById);
        if("add".equals(type)){
            return modelAndView;
        }else{
            DataResult<SchoolAdmissionsPo> schoolAdmissionsById = schoolService.getSchoolAdmissionsById(request);
            modelAndView.addObject("data",schoolAdmissionsById.getResult());
            return modelAndView;
        }
    }

    @GetMapping("addSchool")
    public ModelAndView addSchool(){
        ModelAndView modelAndView = new ModelAndView("schoolManagements/schoolInfo");
        modelAndView.addObject("cityID",appConfig.getCityInfoId());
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


    /**
     * 根据学校id查找学校信息
     */
    @ApiOperation(value = "根据学校id查找学校信息")
    @PostMapping("getSchoolById")
    @ResponseBody
    public DataResult<SchoolPo> getSchoolById(@RequestBody GetSchoolByIdRequest request)
    {
        return schoolService.getSchoolById(request);
    }

    /**
     * 添加学校信息
     */
    @ApiOperation(value = "添加学校信息")
    @PostMapping("addSchool")
    @ResponseBody
    public DataResult<Boolean> addSchool(@RequestBody AddSchoolRequest request) {
        return schoolService.addSchool(request);
    }

    /**
     * 更新学校信息
     */
    @ApiOperation(value = "更新学校信息")
    @PostMapping("updateSchool")
    @ResponseBody
    public DataResult<Boolean> updateSchool(@RequestBody UpdateSchoolRequest request) {
        return schoolService.updateSchool(request);
    }
    /**
     * 更新学校信息页面
     */
    @ApiOperation(value = "更新学校信息页面")
    @GetMapping("editSchool")
    public ModelAndView editSchool(GetSchoolByIdRequest request) {
        ModelAndView modelAndView = new ModelAndView("schoolManagements/schoolEdit");
        modelAndView.addObject("data",schoolService.getSchoolById(request).getResult());

        GetSchoolImageBySchoolIdRequest getSchoolImageBySchoolIdRequest = new GetSchoolImageBySchoolIdRequest();
        getSchoolImageBySchoolIdRequest.setSchoolID(request.getSchoolId());
        modelAndView.addObject("imgs",schoolService.getSchoolImageBySchoolId(getSchoolImageBySchoolIdRequest).getResult());
        modelAndView.addObject("cityID",appConfig.getCityInfoId());
        return modelAndView;
    }

    /**
     * 获取学校图片信息
     */
    @ApiOperation(value = "获取学校图片信息")
    @PostMapping("getSchoolImageBySchoolId")
    @ResponseBody
    public DataResult<List<SchoolImagePo>> getSchoolImageBySchoolId(@RequestBody GetSchoolImageBySchoolIdRequest request) {
        return schoolService.getSchoolImageBySchoolId(request);
    }

    /**
     * 根据学校id查找对应楼盘
     */
    @ApiOperation(value = "根据学校id查找对应楼盘")
    @PostMapping("getEstateBySchoolId")
    @ResponseBody
    public DataResult<List<EstateSchoolPo>> getEstateBySchoolId(@RequestBody GetEstateBySchoolIdRequest request) {
        return schoolService.getEstateBySchoolId(request);
    }

    /**
     * 导入学校excel
     */
    @ApiOperation(value = "导入学校excel")
    @PostMapping("importSchoolExcel")
    @ResponseBody
    public DataResult<Boolean> importSchoolExcel(MultipartFile file) throws IOException {
        return schoolService.importSchoolExcel(file);
    }

    /**
     * 楼盘跳转招生简章
     */
    @ApiOperation(value = "楼盘跳转招生简章")
    @GetMapping("estateJumpSchool")
    public ModelAndView importSchoolExcel(Integer schoolID){
        ModelAndView modelAndView = new ModelAndView("schoolManagements/estateJumpAdmissions");
        modelAndView.addObject("schoolID",schoolID);
        return modelAndView;
    }
}
