package com.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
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
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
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
     * 导出学校excel
     */
    @ApiOperation(value = "导出学校excel")
    @GetMapping("outSchoolExcel")
    @ResponseBody
    public void outSchoolExcel(HttpServletResponse response,SearchSchoolRequest request) throws IOException {
        ClassPathResource file = new ClassPathResource("template/schoolOutTemplate.xls");
        InputStream inputStream = file.getInputStream();
//        File file = ResourceUtils.getFile("classpath:template/schoolOutTemplate.xls");
//        InputStream inputStream = new FileInputStream(file);
        //创建工作薄
        Workbook workbook = new XSSFWorkbook(inputStream);

        //获得工作表
        Sheet sheet = workbook.getSheetAt(1);

        DataResult<PageInfo<SchoolPo>> pageInfoDataResult = schoolService.searchSchool(request);
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(pageInfoDataResult));
        List<SchoolPo> schoolPos = jsonObject.getJSONObject("result").getJSONArray("list").toJavaList(SchoolPo.class);

        for (int i = 0; i < schoolPos.size(); i++) {
            Row row = sheet.createRow(i + 1);
            //基本信息回填
            row.createCell(0).setCellValue(schoolPos.get(i).getSchoolName());
            row.createCell(1).setCellValue(schoolPos.get(i).getSchoolShortName() == null ?"":schoolPos.get(i).getSchoolShortName());
            row.createCell(2).setCellValue(schoolPos.get(i).getSchoolAddress());
            row.createCell(3).setCellValue(schoolPos.get(i).getSchoolGradeName());
            row.createCell(4).setCellValue(schoolPos.get(i).getDistrictName());
            row.createCell(5).setCellValue(schoolPos.get(i).getGscopeName());
            row.createCell(6).setCellValue(schoolPos.get(i).getSchoolTypeName());
            row.createCell(7).setCellValue(schoolPos.get(i).getLatitudes());
            row.createCell(8).setCellValue(schoolPos.get(i).getLongitudes());
            row.createCell(9).setCellValue(schoolPos.get(i).getSchoolPropertyName());
            row.createCell(10).setCellValue(schoolPos.get(i).getSequence() == null ? "" : schoolPos.get(i).getSequence().toString());
            row.createCell(11).setCellValue(schoolPos.get(i).getRecommendLabel() == null ? "" : schoolPos.get(i).getRecommendLabel());
            row.createCell(12).setCellValue(schoolPos.get(i).getEnrollmentYear() == null ? "" : schoolPos.get(i).getEnrollmentYear()+"");
            row.createCell(13).setCellValue(schoolPos.get(i).getEnrollmentScore() == null ? "" : (Integer)schoolPos.get(i).getEnrollmentScore().intValue()+"");
            row.createCell(14).setCellValue(schoolPos.get(i).getFeatureLabel() == null ? "" : schoolPos.get(i).getFeatureLabel());
            row.createCell(15).setCellValue(schoolPos.get(i).getSchoolInfo() == null ? "" : schoolPos.get(i).getSchoolInfo());
            row.createCell(16).setCellValue(schoolPos.get(i).getHeadMasterInfo() == null ? "" : schoolPos.get(i).getHeadMasterInfo());
            row.createCell(17).setCellValue(schoolPos.get(i).getTeachersInfo() == null ? "" : schoolPos.get(i).getTeachersInfo());
            row.createCell(18).setCellValue(schoolPos.get(i).getFacilitiesInfo() == null ? "" : schoolPos.get(i).getFacilitiesInfo());
            row.createCell(19).setCellValue(schoolPos.get(i).getAwardsInfo() == null ? "" : schoolPos.get(i).getAwardsInfo());
            row.createCell(20).setCellValue(schoolPos.get(i).getSchoolFeature() == null ? "" : schoolPos.get(i).getSchoolFeature());
            row.createCell(21).setCellValue(schoolPos.get(i).getTrafficInfo() == null ? "" : schoolPos.get(i).getTrafficInfo());
            row.createCell(22).setCellValue(schoolPos.get(i).getEnrollmentTel() == null ? "" : schoolPos.get(i).getEnrollmentTel());



            //招生简章年份+招生简章描述
            SearchSchoolAdmissionsRequest searchSchoolAdmissionsRequest = new SearchSchoolAdmissionsRequest();
            searchSchoolAdmissionsRequest.setSchoolID(schoolPos.get(i).getSchoolID());
            DataResult<List<SchoolAdmissionsPo>> listDataResult = schoolService.searchSchoolAdmissions(searchSchoolAdmissionsRequest);
            List<SchoolAdmissionsPo> result1 = JSON.parseObject(JSON.toJSONString(listDataResult)).getJSONArray("result").toJavaList(SchoolAdmissionsPo.class);
            if(result1 != null && result1.size() > 0){
                row.createCell(23).setCellValue(result1.get(0).getDescription());
            }
            //获取对应小区IDS
            GetEstateBySchoolIdRequest getEstateBySchoolIdRequest = new GetEstateBySchoolIdRequest();
            getEstateBySchoolIdRequest.setSchoolId(schoolPos.get(i).getSchoolID());
            DataResult<List<EstateSchoolPo>> estateBySchoolId = schoolService.getEstateBySchoolId(getEstateBySchoolIdRequest);
            List<EstateSchoolPo> result = JSON.parseObject(JSON.toJSONString(estateBySchoolId)).getJSONArray("result").toJavaList(EstateSchoolPo.class);
            String estateIds = "";
            for (int j = 0; j < result.size(); j++) {
                estateIds += result.get(j).getEstateID() + ",";
            }
            row.createCell(24).setCellValue(estateIds.equals("") ? "": estateIds.substring(0,estateIds.length() - 1));
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhmmss");
        // 设置response的Header
        response.setCharacterEncoding("UTF-8");
        //Content-Disposition的作用：告知浏览器以何种方式显示响应返回的文件，用浏览器打开还是以附件的形式下载到本地保存
        //attachment表示以附件方式下载 inline表示在线打开 "Content-Disposition: inline; filename=文件名.mp3"
        // filename表示文件的默认名称，因为网络传输只支持URL编码的相关支付，因此需要将文件名URL编码后进行传输,前端收到后需要反编码才能获取到真正的名称
        response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(sdf.format(new Date()) + ".xls", "UTF-8"));
        // 告知浏览器文件的大小
        response.addHeader("Pargam", "no-cache");
        response.addHeader("Cache-Control", "no-cache");
        response.setContentType("application/octet-stream;charset=UTF-8");
        OutputStream os = response.getOutputStream();
        workbook.write(os);
        os.flush();
        os.close();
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

    /**
     * 下载模板
     */
    @ApiOperation(value = "下载导入学校模板")
    @GetMapping("downLoadTemplate")
    public void downLoadTemplate(HttpServletResponse response) throws IOException {
//        ClassPathResource file = new ClassPathResource("template/schoolTemplate.xls");
//        InputStream inputStream = file.getInputStream();
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("template/schoolTemplate.xls");
        InputStream inputStream = resources[0].getInputStream();
        InputStream fis = new BufferedInputStream(inputStream);
        byte[] buffer = new byte[fis.available()];
        fis.read(buffer);
        fis.close();

        // 设置response的Header
        response.setCharacterEncoding("UTF-8");
        //Content-Disposition的作用：告知浏览器以何种方式显示响应返回的文件，用浏览器打开还是以附件的形式下载到本地保存
        //attachment表示以附件方式下载 inline表示在线打开 "Content-Disposition: inline; filename=文件名.mp3"
        // filename表示文件的默认名称，因为网络传输只支持URL编码的相关支付，因此需要将文件名URL编码后进行传输,前端收到后需要反编码才能获取到真正的名称
        response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("学校导入模板.xls", "UTF-8"));
        // 告知浏览器文件的大小
        response.addHeader("Content-Length", "" + resources[0].getFile().length());
        OutputStream outputStream = new BufferedOutputStream(response.getOutputStream());
        response.setContentType("application/octet-stream");
        outputStream.write(buffer);
        outputStream.flush();
        outputStream.close();
    }
}
