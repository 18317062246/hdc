package com.hdc.service.dubbo.estate;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.building.*;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.service.service.dubbo.APermissionService;
import com.hdc.service.service.estate.BuildingService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IBuildingDubboService.class)
public class BuildingDubboService implements IBuildingDubboService {
    @Autowired
    private BuildingService buildingService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 栋座列表分页查询
     */
    @Override
    public DataResult<PageInfo<BuildingPo>> searchBuilding(SearchBuildingRequest request) {
        return DataResult.Success(buildingService.searchBuilding(request));
    }

    /**
     * 添加栋座
     */
    @Override
    public DataResult<Long> addBuilding(AddBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.addBuilding(request));
    }

    /**
     * 编辑栋座
     */
    @Override
    public DataResult<Boolean> editBuilding(EditBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.editBuilding(request));
    }

    /**
     * 根据栋座id 获取栋座信息
     */
    @Override
    public DataResult<BuildingPo> getBuildingById(GetBuildingByIdRequest request) {
        return DataResult.Success(buildingService.getBuildingById(request));
    }

    /**
     * 获取栋座id
     */
    @Override
    public DataResult<Long> getBuildingByIDType(GetBuildingByIDTypeRequest request) {
        return DataResult.Success(buildingService.getBuildingByIDType(request));
    }

    /**
     * 批量添加栋座
     */
    @Override
    public DataResult<Boolean> batchAddBuilding(BatchAddBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchAddBuilding(request));
    }

    /**
     * 批量生成栋座
     */
    @Override
    public DataResult<Boolean> batchGenerateBuilding(BatchGenerateBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchGenerateBuilding(request));
    }

    /**
     * 删除栋座
     */
    @Override
    public DataResult<Boolean> deleteBuilding(DeleteBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.deleteBuilding(request));
    }

    /**
     * 批量转移栋座
     */
    @Override
    public DataResult<Boolean> batchTransferBuilding(BatchTransferBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchTransferBuilding(request));
    }

    /**
     * 批量合并楼盘
     */
    @Override
    public DataResult<Boolean> batchMergeBuilding(BatchMergeBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchMergeBuilding(request));
    }

    /**
     * 批量锁定/解锁
     */
    @Override
    public DataResult<Boolean> batchSetLockBuilding(BatchSetLockBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchSetLockBuilding(request));
    }

    /**
     * 设置栋座继承修改
     */
    @Override
    public DataResult<Boolean> isInheritUpdateBuilding(IsInheritUpdateBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.isInheritUpdateBuilding(request));
    }

    /**
     * 获取和楼盘端口一致的栋座
     */
    @Override
    public DataResult<PageInfo<BuildingPo>> searchBuildingByEstatePeerCompany(SearchBuildingByEstatePeerCompanyRequest request) {
        return DataResult.Success(buildingService.searchBuildingByEstatePeerCompany(request));
    }

    /**
     * 修改栋座竣工年份
     */
    @Override
    public DataResult<Boolean> updateBuildingCompleteYear(UpdateBuildingCompleteYearRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.updateBuildingCompleteYear(request));
    }

    /**
     * 批量更新栋座学校
     */
    @Override
    public DataResult<Boolean> batchUpdateBuildingSchool(BatchUpdateBuildingSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchUpdateBuildingSchool(request));
    }
    /*
     * @Author huzq
     * @Description   根据楼盘名称和 栋座名称，模糊查询
     * @Date 17:43 2022/9/8
     * @Param [request]
     * @return com.github.pagehelper.PageInfo<com.hdc.entity.po.building.BuildingPo>
     **/
    @Override
    public DataResult<PageInfo<BuildingPo>> searchBuildingList(SearchBuildingRequest request) {
        return DataResult.Success(buildingService.searchBuildingList(request));
    }
}
