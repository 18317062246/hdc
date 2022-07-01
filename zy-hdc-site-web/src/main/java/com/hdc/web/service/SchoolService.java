package com.hdc.web.service;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.district.GetAllDistrictRequest;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.estate.EditEstateSchoolRequest;
import com.hdc.entity.dto.request.gscope.SearchGscopeRequest;
import com.hdc.entity.dto.request.school.*;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.po.baseInfo.GscopePo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.school.SchoolAdmissionsPo;
import com.hdc.entity.po.school.SchoolImagePo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.web.config.AppConfig;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import sun.misc.Cleaner;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 学校服务接
 * */
@Service
public class SchoolService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;
    @Autowired
    private AppConfig appConfig;
    private int[] rows = {0,2,3,4,5,6,7,8,9,12,23};
    private List<DistrictPo> districtList = null;
    private List<EnumItemPo> schoolTypeList = null;
    private List<EnumItemPo> schoolGradeList = null;
    private List<EnumItemPo> schooPropertysList = null;
    private List<GscopePo> gscopeList = null;

    /**
     * 搜索学校
     */
    public DataResult<PageInfo<SchoolPo>> searchSchool(SearchSchoolRequest request) {
        DataResult<PageInfo<SchoolPo>>  result = new DataResult<PageInfo<SchoolPo>>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_SEARCHSCHOOL,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> batchDeleteSchool(BatchDeleteSchoolRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_BATCHDELETE,request,result.getClass());
        return result;
    }

    public DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(SearchSchoolAdmissionsRequest request) {
        DataResult<List<SchoolAdmissionsPo>> result = new DataResult<List<SchoolAdmissionsPo>>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADMISSIONS,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteSchoolAdmissions(DeleteSchoolAdmissionsRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_DELETEADMISSIONS,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> addSchoolAdmissions(AddSchoolAdmissionsRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADDADMISSIONS,request,result.getClass());
        return result;
    }

    public DataResult<SchoolAdmissionsPo> getSchoolAdmissionsById(GetSchoolAdmissionsByIdRequest request) {
        DataResult<SchoolAdmissionsPo> result = new DataResult<SchoolAdmissionsPo>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADDADMISSIONSBYID,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> updateSchoolAdmissions(UpdateSchoolAdmissionsRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_UPDATEADMISSIONSBYID,request,result.getClass());
        return result;
    }

    public DataResult<SchoolPo> getSchoolById(GetSchoolByIdRequest request) {
        DataResult<SchoolPo> result = new DataResult<SchoolPo>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_GETSCHOOLBYID,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> addSchool(AddSchoolRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADDSCHOOL,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> updateSchool(UpdateSchoolRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_UPDATESCHOOL,request,result.getClass());
        return result;
    }

    public DataResult<List<SchoolImagePo>> getSchoolImageBySchoolId(GetSchoolImageBySchoolIdRequest request) {
        DataResult<List<SchoolImagePo>> result = new DataResult<List<SchoolImagePo>>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_SCHOOLIMAGEBYSCHOOLID,request,result.getClass());
        return result;
    }

    public DataResult<List<EstateSchoolPo>> getEstateBySchoolId(GetEstateBySchoolIdRequest request) {
        DataResult<List<EstateSchoolPo>> result = new DataResult<List<EstateSchoolPo>>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_GETESTATEBYSCHOOLID,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> checkSchoolName(CheckSchoolNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_CHECKSCHOOLNAME,request,result.getClass());
        return result;
    }

    public DataResult<Boolean> importSchoolExcel(MultipartFile file) throws IOException {
        //初始化字典数据,避免每次都查询
        initData();
        DataResult<Boolean> result = new DataResult<Boolean>();

        List<Integer> rowsList = Arrays.stream(rows).boxed().collect(Collectors.toList());


        InputStream inputStream = file.getInputStream();

        //创建工作薄
        Workbook workbook = new XSSFWorkbook(inputStream);

        //获得工作表
        Sheet sheet = workbook.getSheetAt(1);

        //获得行
        //先检查数据是否合法,必填数据是否填写
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            //获得单元格
            for (int j = 0; j < row.getLastCellNum(); j++) {
                Cell cell = row.getCell(j);
                if(cell == null){
                    if(rowsList.contains(j)){
                        result = DataResult.Fail(-1,"line:"+i+",row:"+j+"为必填项不得为空",false);
                        return result;
                    }
                }else{
                    cell.setCellType(1);
                }
            }
        }

        //循环行插入
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            excelRowToSchool(sheet.getRow(i));
        }
        inputStream.close();
        result = DataResult.Success(true,"导入成功");
        return result;
    }


    public void excelRowToSchool(Row row){
        SchoolPo schoolPo = new SchoolPo();
        //将单元格属性更新为文本型
        for (int i = 0; i < row.getLastCellNum(); i++) {
            if(row.getCell(i) != null){
                row.getCell(i).setCellType(1);
            }
        }

        //赋值学校对象
        schoolPo.setSchoolName(row.getCell(0).getStringCellValue());
        schoolPo.setSchoolShortName(row.getCell(1)==null ? null : row.getCell(1).getStringCellValue());
        schoolPo.setSchoolAddress(row.getCell(2).getStringCellValue());
        schoolPo.setSchoolGrade(this.schoolGradeList.stream().filter(obj -> obj.getItemName().equals(row.getCell(3).getStringCellValue())).findAny().orElse(null).getItemID());
        schoolPo.setDistrictID(this.districtList.stream().filter(obj -> obj.getDistrictName().equals(row.getCell(4).getStringCellValue())).findAny().orElse(null).getDistrictID());
        schoolPo.setGscopeID(this.gscopeList.stream().filter(obj -> obj.getGscopeName().equals(row.getCell(5).getStringCellValue())).findAny().orElse(null).getGscopeID());
        schoolPo.setSchoolType(this.schoolTypeList.stream().filter(obj -> obj.getItemName().equals(row.getCell(6).getStringCellValue())).findAny().orElse(null).getItemID());
        schoolPo.setLatitudes(Float.parseFloat(row.getCell(7).getStringCellValue()));
        schoolPo.setLongitudes(Float.parseFloat(row.getCell(8).getStringCellValue()));
        schoolPo.setSchoolProperty(this.schooPropertysList.stream().filter(obj -> obj.getItemName().equals(row.getCell(9).getStringCellValue())).findAny().orElse(null).getItemID());
        schoolPo.setSequence(row.getCell(10) == null || "".equals(row.getCell(10).getStringCellValue())? null :Integer.parseInt(row.getCell(10).getStringCellValue()));
        schoolPo.setRecommendLabel(row.getCell(11) == null ? null : row.getCell(11).getStringCellValue());
        Double v = Double.parseDouble(row.getCell(12).getStringCellValue());
        schoolPo.setEnrollmentYear(v.intValue());
        schoolPo.setEnrollmentScore(row.getCell(13) == null || StringUtils.isEmpty(row.getCell(13).getStringCellValue()) ? null: BigDecimal.valueOf(Long.parseLong(row.getCell(13).getStringCellValue())));
        schoolPo.setFeatureLabel(row.getCell(14) == null ? null :row.getCell(14) == null ? null :row.getCell(20).getStringCellValue());
        schoolPo.setSchoolInfo(row.getCell(15) == null ? null :row.getCell(15).getStringCellValue());
        schoolPo.setHeadMasterInfo(row.getCell(16) == null ? null :row.getCell(16).getStringCellValue());
        schoolPo.setTeachersInfo(row.getCell(17) == null ? null :row.getCell(17).getStringCellValue());
        schoolPo.setFacilitiesInfo(row.getCell(18) == null ? null :row.getCell(18).getStringCellValue());
        schoolPo.setAwardsInfo(row.getCell(19) == null ? null :row.getCell(19).getStringCellValue());
        schoolPo.setSchoolFeature(row.getCell(20) == null ? null :row.getCell(20).getStringCellValue());
        schoolPo.setTrafficInfo(row.getCell(21) == null ? null :row.getCell(21).getStringCellValue());
        schoolPo.setEnrollmentTel(row.getCell(22) == null ? null :row.getCell(22).getStringCellValue());
        schoolPo.setCityID(appConfig.getCityInfoId());
        CheckSchoolNameRequest checkSchoolNameRequest = new CheckSchoolNameRequest();
        checkSchoolNameRequest.setSchoolName(schoolPo.getSchoolName());
        checkSchoolNameRequest.setDistrictId(schoolPo.getDistrictID());
        DataResult<Boolean> result1 = this.checkSchoolName(checkSchoolNameRequest);
        if (!result1.getResult()) {
            //########添加########
            //封装学校请求参数添加
            AddSchoolRequest addSchoolRequest = new AddSchoolRequest();
            addSchoolRequest.setModel(schoolPo);
            DataResult<Boolean> result = new DataResult<Boolean>();
            restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADDSCHOOL,addSchoolRequest,result.getClass());
            //获取主键schoolID
            SearchSchoolRequest searchSchoolRequest = new SearchSchoolRequest();
            searchSchoolRequest.setSchoolNameMatch(schoolPo.getSchoolName());
            searchSchoolRequest.setPageIndex(1);
            searchSchoolRequest.setPageSize(10);
            DataResult<PageInfo<SchoolPo>>  resultSchoolPo = new DataResult<PageInfo<SchoolPo>>();
            resultSchoolPo= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_SEARCHSCHOOL,searchSchoolRequest,resultSchoolPo.getClass());
            List<SchoolPo> schoolPos = JSON.parseObject(JSON.toJSONString(resultSchoolPo)).getJSONObject("result").getJSONArray("list").toJavaList(SchoolPo.class);
            //赋值招生简章
            SchoolAdmissionsPo schoolAdmissionsPo = new SchoolAdmissionsPo();
            Calendar calendar = Calendar.getInstance();
            schoolAdmissionsPo.setGuideYear(calendar.get(Calendar.YEAR));
            schoolAdmissionsPo.setDescription(row.getCell(23).getStringCellValue());
            schoolAdmissionsPo.setSchoolID(schoolPos.get(0).getSchoolID());
            //封装招生简章请求参数
            AddSchoolAdmissionsRequest admissionsRequest = new AddSchoolAdmissionsRequest();
            admissionsRequest.setModel(schoolAdmissionsPo);
            //添加招生简章
            restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADDADMISSIONS,admissionsRequest,result.getClass());
            //添加对应小区
            if(row.getCell(24) != null && !StringUtils.isEmpty(row.getCell(24).getStringCellValue())){
                String[] estateIds = row.getCell(24).getStringCellValue().split(",");
                AddEstateSchoolRequest addEstateSchoolRequest = new AddEstateSchoolRequest();
                addEstateSchoolRequest.setSchoolID(schoolPos.get(0).getSchoolID());
                int[] estates = Arrays.asList(estateIds).stream().mapToInt(Integer::parseInt).toArray();
                addEstateSchoolRequest.setEstateIds(estates);
                restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADDESTATESCHOOL,addEstateSchoolRequest,result.getClass());
            }
        }else{
            //########修改########
            //获取主键schoolID
            SearchSchoolRequest searchSchoolRequest = new SearchSchoolRequest();
            searchSchoolRequest.setSchoolNameMatch(schoolPo.getSchoolName());
            searchSchoolRequest.setPageIndex(1);
            searchSchoolRequest.setPageSize(10);
            DataResult<PageInfo<SchoolPo>>  resultSchoolPo = new DataResult<PageInfo<SchoolPo>>();
            resultSchoolPo= restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_SEARCHSCHOOL,searchSchoolRequest,resultSchoolPo.getClass());
            List<SchoolPo> schoolPos = JSON.parseObject(JSON.toJSONString(resultSchoolPo)).getJSONObject("result").getJSONArray("list").toJavaList(SchoolPo.class);
            schoolPo.setSchoolID(schoolPos.get(0).getSchoolID());
            schoolPo.setUpdateTime(new Date());
            //封装学校请求参数修改
            UpdateSchoolRequest updateSchoolRequest = new UpdateSchoolRequest();
            updateSchoolRequest.setModel(schoolPo);
            DataResult<Boolean> result = new DataResult<Boolean>();
            restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_UPDATESCHOOL,updateSchoolRequest,result.getClass());


            //招生简章年份+招生简章描述
            SearchSchoolAdmissionsRequest searchSchoolAdmissionsRequest = new SearchSchoolAdmissionsRequest();
            searchSchoolAdmissionsRequest.setSchoolID(schoolPo.getSchoolID());
            DataResult<List<SchoolAdmissionsPo>> listDataResult = this.searchSchoolAdmissions(searchSchoolAdmissionsRequest);
            List<SchoolAdmissionsPo> result2 = JSON.parseObject(JSON.toJSONString(listDataResult)).getJSONArray("result").toJavaList(SchoolAdmissionsPo.class);
            if(result2 != null && result2.size() > 0){
                if(row.getCell(23) != null && !StringUtils.isEmpty(row.getCell(23).toString())){
                    UpdateSchoolAdmissionsRequest updateSchoolAdmissionsRequest = new UpdateSchoolAdmissionsRequest();
                    SchoolAdmissionsPo schoolAdmissionsPo = new SchoolAdmissionsPo();
                    schoolAdmissionsPo.setAdmissionsID(result2.get(0).getAdmissionsID());
                    schoolAdmissionsPo.setSchoolID(schoolPo.getSchoolID());
                    schoolAdmissionsPo.setGuideYear(result2.get(0).getGuideYear());
                    schoolAdmissionsPo.setDescription(row.getCell(23).getStringCellValue() );
                    updateSchoolAdmissionsRequest.setModel(schoolAdmissionsPo);
                    this.updateSchoolAdmissions(updateSchoolAdmissionsRequest);
                }
            }else{
                if(row.getCell(23) != null && !StringUtils.isEmpty(row.getCell(23).toString())) {
                    //封装招生简章请求参数
                    AddSchoolAdmissionsRequest admissionsRequest = new AddSchoolAdmissionsRequest();
                    SchoolAdmissionsPo schoolAdmissionsPo = new SchoolAdmissionsPo();
                    schoolAdmissionsPo.setSchoolID(schoolPo.getSchoolID());
                    Calendar instance = Calendar.getInstance();
                    schoolAdmissionsPo.setGuideYear(instance.get(Calendar.YEAR));
                    schoolAdmissionsPo.setDescription(row.getCell(23).getStringCellValue() );
                    admissionsRequest.setModel(schoolAdmissionsPo);
                    //添加招生简章
                    restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_ADDADMISSIONS, admissionsRequest, result.getClass());
                }
            }

            //对应小区
            if(row.getCell(24) != null && !StringUtils.isEmpty(row.getCell(24).toString())){
                String[] estateIds = row.getCell(24).getStringCellValue().split(",");
                AddEstateSchoolRequest addEstateSchoolRequest = new AddEstateSchoolRequest();
                addEstateSchoolRequest.setSchoolID(schoolPos.get(0).getSchoolID());
                int[] estates = Arrays.asList(estateIds).stream().mapToInt(Integer::parseInt).toArray();
                addEstateSchoolRequest.setEstateIds(estates);
                restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_RESTADDESTATESCHOOL,addEstateSchoolRequest,result.getClass());

            }
        }
    }

    public void initData(){
        if(this.districtList == null){
            GetAllDistrictRequest request = new GetAllDistrictRequest();
            request.setDistrictNameMatch("");
            DataResult<List<DistrictPo>> result = new DataResult<List<DistrictPo>>();
            result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_GETALLDISTRICT, request, result.getClass());
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.districtList = jsonObject.getJSONArray("result").toJavaList(DistrictPo.class);
        }
        if(this.schoolTypeList == null){
            SearchEnumItemRequest request = new SearchEnumItemRequest();
            request.setEnumId(6);
            DataResult<List<EnumItemPo>> result = new DataResult<List<EnumItemPo>>();
            result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.schoolTypeList = jsonObject.getJSONArray("result").toJavaList(EnumItemPo.class);
        }

        if(this.schoolGradeList == null){
            SearchEnumItemRequest request = new SearchEnumItemRequest();
            request.setEnumId(7);
            DataResult<List<EnumItemPo>> result = new DataResult<List<EnumItemPo>>();
            result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.schoolGradeList = jsonObject.getJSONArray("result").toJavaList(EnumItemPo.class);
        }
        if(this.schooPropertysList == null){
            SearchEnumItemRequest request = new SearchEnumItemRequest();
            request.setEnumId(8);
            DataResult<List<EnumItemPo>> result = new DataResult<List<EnumItemPo>>();
            result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.schooPropertysList = jsonObject.getJSONArray("result").toJavaList(EnumItemPo.class);
        }
        if (this.gscopeList == null) {
            SearchGscopeRequest request = new SearchGscopeRequest();
            request.setPageIndex(0);
            request.setPageSize(999);
            DataResult<PageInfo<Map<String,Object>>> result = new DataResult<PageInfo<Map<String,Object>>>();
            result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_SEARCHGSCOPE, request, result.getClass());
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.gscopeList = jsonObject.getJSONObject("result").getJSONArray("list").toJavaList(GscopePo.class);
        }

    }


}