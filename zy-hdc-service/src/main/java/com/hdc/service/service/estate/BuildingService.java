package com.hdc.service.service.estate;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.building.*;
import com.hdc.entity.po.building.BuildingPo;
import org.springframework.stereotype.Service;

/**
 * 栋座服务
 * */
@Service
public class BuildingService {

    /**
     * 栋座列表分页查询
     */
    public PageInfo<BuildingPo> searchBuilding(SearchBuildingRequest request) {
        return null;
    }

    /**
     * 添加栋座
     */
    public Long addBuilding(AddBuildingRequest request) {
        return 0L;
    }

    /**
     * 编辑栋座
     */
    public Integer editBuilding(EditBuildingRequest request) {
        return 0;
    }

    /**
     * 根据栋座id 获取栋座信息
     */
    public BuildingPo getBuildingById(GetBuildingByIdRequest request) {
        return null;
    }

    /**
     * 获取栋座id
     */
    public Long getBuildingByPrimaryId(GetBuildingByPrimaryIdRequest request) {
        return 0L;
    }

    /**
     * 批量添加栋座
     */
    public boolean batchAddBuilding(BatchAddBuildingRequest request) {
        return false;
    }

    /**
     * 批量生成栋座
     */
    public boolean batchGenerateBuilding(BatchGenerateBuildingRequest request) {
        return false;
    }

    /**
     * 删除栋座
     */
    public boolean deleteBuilding(DeleteBuildingRequest request) {
        return false;
    }

    /**
     * 批量转移栋座
     */
    public boolean batchTransferBuilding(BatchTransferBuildingRequest request) {
        return false;
    }

    /**
     * 批量合并楼盘
     */
    public boolean batchMergeBuilding(BatchMergeBuildingRequest request) {
        return false;
    }

    /**
     * 批量锁定/解锁
     */
    public boolean batchSetLockBuilding(BatchSetLockBuildingRequest request) {
        return false;
    }

    /**
     * 设置栋座继承修改
     */
    public boolean isInheritUpdateBuilding(IsInheritUpdateBuildingRequest request) {
        return false;
    }

    /**
     * 获取和楼盘端口一致的栋座
     */
    public PageInfo<BuildingPo> searchBuildingByEstatePeerCompany(SearchBuildingByEstatePeerCompanyRequest request) {
        return null;
    }

    /**
     * 修改栋座竣工年份
     */
    public boolean updateBuildingCompleteYear(UpdateBuildingCompleteYearRequest request) {
        return false;
    }

    /**
     * 批量更新栋座学校
     */
    public boolean batchUpdateBuildingSchool(BatchUpdateBuildingSchoolRequest request) {
        return false;
    }
}
