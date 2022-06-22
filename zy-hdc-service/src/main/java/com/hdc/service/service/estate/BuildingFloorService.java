package com.hdc.service.service.estate;

import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.buildingFloor.*;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.service.dao.estate.*;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 栋座服务
 * */
@Service
public class BuildingFloorService {

    @Autowired
    private BuildingFloorDao buildingFloorDao;

    /**
     * 获取栋座楼层列表
     */
    public List<BuildingFloorPo> getBuildingFloorByBuildingId(GetBuildingFloorByBuildingIdRequest request) {
        if (request.getBuildingId() == null || request.getBuildingId() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return buildingFloorDao.getByBuildingId(request.getBuildingId());
    }

    /**
     * 获取栋座楼层信息
     */
    public BuildingFloorPo getBuildingFloorByFloorId(GetBuildingFloorByFloorIdRequest request) {
        if (request.getFloorId() == null || request.getFloorId() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }

        return buildingFloorDao.getById(request.getFloorId());
    }

    /**
     * 增加楼层动作信息
     */
    @Transactional
    public Boolean batchAddOrUpdateBuildingFloor(BatchAddOrUpdateBuildingFloorRequest request) {
        if (CollectionUtils.isEmpty(request.getModels())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        List<BuildingFloorPo> addList = request.getModels().stream().filter(x -> (x.getFloorID() == null || x.getFloorID() == 0)).collect(Collectors.toList());
        List<BuildingFloorPo> updateList = request.getModels().stream().filter(x -> (x.getFloorID() != null && x.getFloorID() > 0)).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addList)) {
            List<BuildingFloorPo> floorPos = buildingFloorDao.getByBuildingId(addList.get(0).getBuildingID());
            if (!CollectionUtils.isEmpty(floorPos)) {
                floorPos.forEach(x -> {
                    addList.forEach(y -> {
                        if (x.getFloorName().equals(y.getFloorName())) {
                            Throwable throwable = new Throwable(String.format("栋座已存在楼层名称为：%s", y.getFloorName()));
                            throw new RuntimeException(throwable);
                        }
                    });
                });
            }
        }
        addList.forEach(x -> {
            buildingFloorDao.insert(x);
        });
        updateList.forEach(x -> {
            buildingFloorDao.updateBatchById(x);
        });
        return true;
    }

    /**
     * 删除栋座楼层
     */
    @Transactional
    public Boolean deleteBuildingFloor(DeleteBuildingFloorRequest request) {
        if (request.getBuildingID() == null && CollectionUtils.isEmpty(request.getFloorIds())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer result = 0;
        if (!CollectionUtils.isEmpty(request.getFloorIds())) {
            result = buildingFloorDao.deleteForIds(request.getFloorIds());
        } else if (request.getBuildingID() != null && request.getBuildingID() > 0) {
            result = buildingFloorDao.deleteForBuildingId(request.getBuildingID());
        }
        return result > -1;
    }

    /**
     * 验证楼层名称
     */
    public Boolean checkBuildingFloor(CheckBuildingFloorRequest request) {
        if (request.getBuildingID() == null || request.getBuildingID() == 0 || StringUtils.isEmpty(request.getFloorName())) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        return buildingFloorDao.checkFloorName(request.getBuildingID(), request.getFloorName()) > 0;
    }


    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    @Transactional
    public Boolean batchGenerateBuildingFloor(BatchGenerateBuildingFloorRequest request) {
        if (request.getModel() == null || request.getModel().getStartFloor() == null || request.getModel().getTotalFloors() == null || request.getModel().getBuildingID() == null) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        buildingFloorDao.batchAdd(request.getModel());
        return true;
    }
    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    @Transactional
    public Boolean updateBuildingFloor(UpdateBuildingFloorRequest request) {
        if (request.getModel() == null || request.getModel().getBuildingID() == null || request.getModel().getFloorID() == null || StringUtils.isEmpty(request.getModel().getFloorName())) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        try {
            Integer result = buildingFloorDao.updateById(request.getModel());
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return true;
    }
    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    @Transactional
    public Boolean addBuildingFloor(AddBuildingFloorRequest request) {
        if (request.getModel() == null || request.getModel().getBuildingID() == null || StringUtils.isEmpty(request.getModel().getFloorName())) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        List<BuildingFloorPo> floorPos = buildingFloorDao.getByBuildingId(request.getModel().getBuildingID());
        if (!CollectionUtils.isEmpty(floorPos)) {
            floorPos.forEach(x -> {
                if (x.getFloorName().equals(request.getModel().getFloorName())) {
                    Throwable throwable = new Throwable(String.format("栋座已存在楼层名称为：%s", request.getModel().getFloorName()));
                    throw new RuntimeException(throwable);
                }
            });
        }
        buildingFloorDao.insert(request.getModel());
        return true;
    }
}