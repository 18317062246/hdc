package com.hdc.web.service;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.school.*;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.school.SchoolAdmissionsPo;
import com.hdc.entity.po.school.SchoolImagePo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 学校服务接
 * */
@Service
public class SchoolService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;
    private int[] rows = {1,3,4,5,6,7,8,9,10,13,24};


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

    public DataResult<Boolean> importSchoolExcel(MultipartFile file) throws IOException {
        DataResult<Boolean> result = new DataResult<Boolean>();

        List<int[]> rowsList = Arrays.asList(rows);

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
                cell.setCellType(1);
                if (rowsList.contains(j)) {
                    result = DataResult.Fail(-1,"line: + "+i+1+",row:"+j+"为必填项不得为空",false);
                    return result;
                }
            }
        }

        //excel转PO
        List<SchoolPo> excelToSchoolPO = new ArrayList<>();
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            excelToSchoolPO.add(excelRowToSchool(sheet.getRow(i)));
        }
        inputStream.close();

        result = DataResult.Success(true,"导入成功");
        return result;
    }


    public SchoolPo excelRowToSchool(Row row){
        SchoolPo schoolPo = new SchoolPo();
        for (int i = 0; i < row.getLastCellNum(); i++) {
            row.getCell(i).setCellType(1);
        }
        schoolPo.setSchoolName(row.getCell(0).getStringCellValue());
        return schoolPo;
    }
}