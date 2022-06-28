package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.ISchoolDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.school.*;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.school.SchoolAdmissionsPo;
import com.hdc.entity.po.school.SchoolImagePo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.service.service.baseInfo.SchoolService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = ISchoolDubboService.class)
public class SchoolDubboService implements ISchoolDubboService {
    @Autowired
    private SchoolService schoolService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 根据学校id查找学校信息
     */
    @Override
    public DataResult<SchoolPo> getSchoolById(GetSchoolByIdRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.school.manager") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.getSchoolById(request));
    }

    /**
     * 添加学校信息
     */
    @Override
    public DataResult<Boolean> addSchool(AddSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.school.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.addSchool(request));
    }

    /**
     * 更新学校信息u
     */
    @Override
    public DataResult<Boolean> updateSchool(UpdateSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.school.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.updateSchool(request));
    }

    /**
     * 搜索学校
     */
    @Override
    public DataResult<PageInfo<SchoolPo>> searchSchool(SearchSchoolRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.school.manager") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.searchSchool(request));
    }

    /**
     * 根据学校id列表批量删除学校
     */
    @Override
    public DataResult<Boolean> batchDeleteSchool(BatchDeleteSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.school.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.batchDeleteSchool(request));
    }

    /**
     * 检查学校名字是否存在
     */
    @Override
    public DataResult<Boolean> checkSchoolName(CheckSchoolNameRequest request) {
        return DataResult.Success(schoolService.checkSchoolName(request));
    }

    /**
     * 根据学校id查找对应楼盘
     */
    @Override
    public DataResult<List<EstateSchoolPo>> getEstateBySchoolId(GetEstateBySchoolIdRequest request) {
        return DataResult.Success(schoolService.getEstateBySchoolId(request));
    }


    /**
     * 新增或更新学校图片
     */
    @Override
    public DataResult<Boolean> addOrUpdateSchoolImage(AddOrUpdateSchoolImageRequest request) {
        if (aPermissionService.verifyPermissions("hdc.school.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.addOrUpdateSchoolImage(request));
    }

    /**
     * 获取学校图片信息
     */
    @Override
    public DataResult<List<SchoolImagePo>> getSchoolImageBySchoolId(GetSchoolImageBySchoolIdRequest request) {
        return DataResult.Success(schoolService.getSchoolImageBySchoolId(request));
    }

    /**
     * 根据ID获取招生简章
     */
    @Override
    public DataResult<SchoolAdmissionsPo> getSchoolAdmissionsById(GetSchoolAdmissionsByIdRequest request) {
        return DataResult.Success(schoolService.getSchoolAdmissionsById(request));
    }


    /**
     * 根据SchoolID获取招生简章列表
     */
    @Override
    public DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(SearchSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.searchSchoolAdmissions(request));
    }


    /**
     * 新增招生简章
     */
    @Override
    public DataResult<Boolean> addSchoolAdmissions(AddSchoolAdmissionsRequest request) {
        if (aPermissionService.verifyPermissions("hdc.school.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.addSchoolAdmissions(request));
    }

    /**
     * 更新招生简章
     */
    @Override
    public DataResult<Boolean> updateSchoolAdmissions(UpdateSchoolAdmissionsRequest request) {
        if (aPermissionService.verifyPermissions("hdc.school.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.updateSchoolAdmissions(request));
    }

    /**
     * 根据ID删除招生简章
     */
    @Override
    public DataResult<Boolean> deleteSchoolAdmissions(DeleteSchoolAdmissionsRequest request) {
        if (aPermissionService.verifyPermissions("hdc.school.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(schoolService.deleteSchoolAdmissions(request));
    }

    /**
     * 根据SchoolID   GuideYear 查看招生简章是否存在
     */
    @Override
    public DataResult<Boolean> getSchoolAdmissionsExists(GetSchoolAdmissionsExistsRequest request) {
        return DataResult.Success(schoolService.getSchoolAdmissionsExists(request));
    }


    /**
     * 导入添加招生简章对应小区管理关系
     */
    @Override
    public DataResult<Boolean> addEstateSchool(AddEstateSchoolRequest request) {
        return DataResult.Success(schoolService.addEstateSchool(request));
    }

    /**
     * 导入学校 重置添加招生简章对应小区管理关系  按照学校清空>添加
     */
    @Override
    public DataResult<Boolean> restAddEstateSchool(AddEstateSchoolRequest request) {
        return DataResult.Success(schoolService.restAddEstateSchool(request));
    }
}
