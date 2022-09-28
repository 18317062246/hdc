package com.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.entity.po.house.UpdateBuildingAndFloorByHouseAPlusIdPo;
import com.hdc.service.utils.AuthUserUtils;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.GenerateBuildingFloorPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BuildingFloorMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Component
@DS("hdc")
public class BuildingFloorDao implements IBaseDao<BuildingFloorPo, Integer> {
    @Resource
    private BuildingFloorMapper buildingFloorMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public BuildingFloorPo insert(BuildingFloorPo t) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        Long id = buildingFloorMapper.insert(t);
        t.setFloorID(id);
        return t;
    }

    public List<Integer> batchAdd(GenerateBuildingFloorPo t) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        return buildingFloorMapper.batchAdd(t);
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    public Integer deleteForIds(List<Integer> integer) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        return buildingFloorMapper.deleteForIds(integer, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    public Integer deleteForBuildingId(Long integer) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        return buildingFloorMapper.deleteForBuildingId(integer, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(BuildingFloorPo t) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        return buildingFloorMapper.updateById(t);
    }

    @Override
    public BuildingFloorPo getById(Integer integer) {

        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        String name = authorizedUserPo.getUserNo();
        String names = authorizedUserPo.getUserName();
        return buildingFloorMapper.getById(integer);
    }

    public List<BuildingFloorPo> getByBuildingId(Long integer) {
        return buildingFloorMapper.getByBuildingId(integer);
    }

    public Integer getByBuildingIdCount(Long integer) {
        return buildingFloorMapper.getByBuildingIdCount(integer);
    }

    public Integer checkFloorName(Long buildingID, String floorName) {
        return buildingFloorMapper.checkFloorName(buildingID, floorName);
    }

    public BuildingFloorPo getBuildingFloorByFloorName(Long buildingID, String floorName) {
        return buildingFloorMapper.getBuildingFloorByFloorName(buildingID, floorName);
    }

    public Integer updateBatchById(BuildingFloorPo t) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        return buildingFloorMapper.updateBatchById(t);
    }

    public Integer updateBatchByIds(BuildingFloorPo t,List<Long> floorIds) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        return buildingFloorMapper.updateBatchByIds(t,floorIds);
    }

    public Integer updateBuildingFloorElectricityAndWaterTypeForHouseId(UpdateBuildingAndFloorByHouseAPlusIdPo po) {
        return buildingFloorMapper.updateBuildingFloorElectricityAndWaterTypeForHouseId(po);
    }
}
