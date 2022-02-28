package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.school.*;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.entity.po.school.SchoolAdmissionsPo;
import com.hdc.entity.po.school.SchoolImagePo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 学校服务接
 * */
@Service
public class SchoolService {

    /**
     * 根据学校id查找学校信息
     */
    public SchoolPo getSchoolById(GetSchoolByIdRequest request) {
        return null;
    }

    /**
     * 添加学校信息
     */
    public Integer addSchool(AddSchoolRequest request) {
        return 0;
    }

    /**
     * 更新学校信息u
     */
    public Integer updateSchool(UpdateSchoolRequest request) {
        return 0;
    }

    /**
     * 搜索学校
     */
    public PageInfo<List<SchoolPo>> searchSchool(SearchSchoolRequest request) {
        return new PageInfo<>();
    }

    /**
     * 根据学校id列表批量删除学校
     */
    public Integer batchDeleteSchool(BatchDeleteSchoolRequest request) {
        return 0;
    }

    /**
     * 检查学校名字是否存在
     */
    public boolean checkSchoolName(CheckSchoolNameRequest request) {
        return false;
    }

    /**
     * 根据学校id查找对应楼盘
     */
    public List<EstateSchoolPo> getEstateBySchoolId(GetEstateBySchoolIdRequest request) {
        return new ArrayList<>();
    }


    /**
     * 新增或更新学校图片
     */
    public boolean addOrUpdateSchoolImage(AddOrUpdateSchoolImageRequest request) {
        return false;
    }

    /**
     * 获取学校图片信息
     */
    public List<SchoolImagePo> getSchoolImageBySchoolId(GetSchoolImageBySchoolIdRequest request) {
        return new ArrayList<>();
    }

    /**
     * 根据ID获取招生简章
     */
    public SchoolAdmissionsPo getSchoolAdmissionsById(GetSchoolAdmissionsByIdRequest request) {
        return null;
    }


    /**
     * 根据SchoolID获取招生简章列表
     */
    public List<SchoolAdmissionsPo> searchSchoolAdmissions(SearchSchoolAdmissionsRequest request) {
        return null;
    }

    /**
     * 新增招生简章
     */
    public Integer addSchoolAdmissions(AddSchoolAdmissionsRequest request) {
        return 0;
    }

    /**
     * 更新招生简章
     */
    public Integer updateSchoolAdmissions(UpdateSchoolAdmissionsRequest request) {
        return 0;
    }

    /**
     * 根据ID删除招生简章
     */
    public Integer deleteSchoolAdmissions(DeleteSchoolAdmissionsRequest request) {
        return 0;
    }

    /**
     * 根据SchoolID   GuideYear 查看招生简章是否存在
     */
    public Integer getSchoolAdmissionsExists(GetSchoolAdmissionsExistsRequest request) {
        return 0;
    }
}