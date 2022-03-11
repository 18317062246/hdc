package com.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.building.BuildingUplinkInfoPo;
import com.hdc.entity.po.estate.EstateUplinkInfoPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BuildingUplinkInfoMapper;
import com.hdc.service.mapper.EstateUplinkInfoMapper;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 楼盘
 */
@Component
@DS("hdc")
public class BuildingUplinkInfoDao {
    @Resource
    private BuildingUplinkInfoMapper buildingUplinkInfoMapper;


    /**
     * 根据buildingId获取信息
     */
    public BuildingUplinkInfoPo getByBuildingId(Long buildingId) {
        return buildingUplinkInfoMapper.getByBuildingId(buildingId);
    }

    /**
     * 根据buildingId获取是否存在
     */
    public Integer getCountByBuildingId(Long buildingId) {
        return buildingUplinkInfoMapper.getCountByBuildingId(buildingId);
    }


    /**
     * 添加
     */
    public Integer insert(BuildingUplinkInfoPo po) {
        return buildingUplinkInfoMapper.insert(po);
    }

    /**
     * 修改
     */
    public Integer updateById(BuildingUplinkInfoPo po) {
        return buildingUplinkInfoMapper.updateById(po);
    }
}