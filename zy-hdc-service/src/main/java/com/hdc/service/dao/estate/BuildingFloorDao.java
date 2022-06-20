package com.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.service.utils.AuthUserUtils;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.GenerateBuildingFloorPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BuildingFloorMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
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
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        Integer id = buildingFloorMapper.insert(t);
        t.setFloorID(id);
        return t;
    }

    public List<Integer> batchAdd(GenerateBuildingFloorPo t) {
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        return buildingFloorMapper.batchAdd(t);
    }
    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    public Integer deleteForIds(List<Integer> integer) {
        return buildingFloorMapper.deleteForIds(integer, authUserUtils.getCurrentUserInfo().getUserNo(), authUserUtils.getCurrentUserInfo().getUserName());
    }

    public Integer deleteForBuildingId(Long integer) {
        return buildingFloorMapper.deleteForBuildingId(integer, authUserUtils.getCurrentUserInfo().getUserNo(), authUserUtils.getCurrentUserInfo().getUserName());
    }

    @Override
    public Integer updateById(BuildingFloorPo t) {
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        return buildingFloorMapper.updateById(t);
    }

    @Override
    public BuildingFloorPo getById(Integer integer) {

        String name=authUserUtils.getCurrentUserInfo().getUserNo();
        String names=authUserUtils.getCurrentUserInfo().getUserName();
        return buildingFloorMapper.getById(integer);
    }

    public List<BuildingFloorPo> getByBuildingId(Long integer) {
        return buildingFloorMapper.getByBuildingId(integer);
    }

    public Integer checkFloorName(Long buildingID, String floorName) {
        return buildingFloorMapper.checkFloorName(buildingID, floorName);
    }
    public Integer updateBatchById(BuildingFloorPo t) {
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        return buildingFloorMapper.updateBatchById(t);
    }
}
