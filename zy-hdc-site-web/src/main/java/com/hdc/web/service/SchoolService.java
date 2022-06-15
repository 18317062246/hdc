package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.school.*;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.school.SchoolAdmissionsPo;
import com.hdc.entity.po.school.SchoolImagePo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学校服务接
 * */
@Service
public class SchoolService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;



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
}