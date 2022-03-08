package com.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.house.HousePo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.HouseMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 房间
 */
@Component
@DS("hdc")
public class HouseDao implements IBaseDao<HousePo, Long> {
    @Resource
    private HouseMapper houseMapper;

    @Override
    public HousePo insert(HousePo t) {
        return null;
    }

    @Override
    public Integer markForDelete(Long aLong) {
        return null;
    }

    @Override
    public Integer updateById(HousePo t) {
        return null;
    }

    @Override
    public HousePo getById(Long aLong) {
        return null;
    }
    public List<String> isContractProperty(List<Long> houseIDs, List<Long> buildingIDs)
    {
        return houseMapper.isContractProperty(houseIDs,buildingIDs);
    }

    /**
     * 根据栋座id 锁定下面所有房间
     */
    public Integer lockHouseByBuildingId(Long buildingId)
    {
        return houseMapper.lockHouseByBuildingId(buildingId);
    }
}
