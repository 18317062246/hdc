package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.entity.po.house.HousePo;
import com.centaline.hdc.entity.po.operationLog.CCAIUpdateLog;
import com.centaline.hdc.service.mapper.CCAIUpdateMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;

@Component
@DS("hdc")
public class CCAIUpdateDao {
    @Resource
    private CCAIUpdateMapper ccaiUpdateMapper;

    public void addEstateChange(EstatePo estate, EstatePo oldEstate) {
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        if(estate.getCertName() == null)
        {
            estate.setCertName("");
        }
        if(oldEstate.getCertName() == null)
        {
            oldEstate.setCertName("");
        }
        if (!estate.getCertName().equals(oldEstate.getCertName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setEstateID(estate.getEstateID());
            ccaiUpdateLog.setOldValue(oldEstate.getCertName());
            ccaiUpdateLog.setNewValue(estate.getCertName());
            ccaiUpdateLog.setUpdateLog(String.format("【楼盘产证名】由{%s}改成{%s}", oldEstate.getCertName(), estate.getCertName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        } else if (StringUtils.isEmpty(oldEstate.getCertName()) && estate.getEstateName() != null && !estate.getEstateName().equals(oldEstate.getEstateName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setEstateID(estate.getEstateID());
            ccaiUpdateLog.setOldValue(oldEstate.getEstateName());
            ccaiUpdateLog.setNewValue(estate.getEstateName());
            ccaiUpdateLog.setUpdateLog(String.format("【楼盘名】由{%s}改成{%s}", oldEstate.getEstateName(), estate.getEstateName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }

    public void addBuildingChange(BuildingPo building, BuildingPo oldBuilding,EstatePo estatePo) {
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();

        if(building.getCertName() == null)
        {
            building.setCertName("");
        }
        if(oldBuilding.getCertName() == null)
        {
            oldBuilding.setCertName("");
        }
        if (!building.getCertName().equals(oldBuilding.getCertName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setBuildingID(building.getBuildingID());
            ccaiUpdateLog.setOldValue(oldBuilding.getCertName());
            ccaiUpdateLog.setNewValue(building.getCertName());
            ccaiUpdateLog.setUpdateLog(String.format("【栋座产证名】由{%s}改成{%s},【楼盘名】{%s}",
                    oldBuilding.getCertName(), building.getCertName(),estatePo.getEstateName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        } else if (StringUtils.isEmpty(oldBuilding.getCertName()) && building.getBuildingName() != null && !building.getBuildingName().equals(oldBuilding.getBuildingName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setBuildingID(building.getBuildingID());
            ccaiUpdateLog.setOldValue(oldBuilding.getBuildingName());
            ccaiUpdateLog.setNewValue(building.getBuildingName());
            ccaiUpdateLog.setUpdateLog(String.format("【栋座名】由{%s}改成{%s},【楼盘名】{%s},"
                    , oldBuilding.getBuildingName(), building.getBuildingName(),estatePo.getEstateName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }
    public void addHouseChange(HousePo house, HousePo oldHouse,EstatePo estatePo,BuildingPo buildingPo) {
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        if(house.getHouseRightName() == null)
        {
            house.setHouseRightName("");
        }
        if(oldHouse.getHouseRightName() == null)
        {
            oldHouse.setHouseRightName("");
        }
        if (!house.getHouseRightName().equals(oldHouse.getHouseRightName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(oldHouse.getHouseRightName());
            ccaiUpdateLog.setNewValue(house.getHouseRightName());
            ccaiUpdateLog.setUpdateLog(String.format("【房号产证名】由{%s}改成{%s},【楼盘名】{%s},【栋座名】{%s}",
                    oldHouse.getHouseRightName(), house.getHouseRightName(),estatePo.getEstateName(),buildingPo.getBuildingName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        } else if (StringUtils.isEmpty(oldHouse.getHouseRightName()) &&  house.getRoomNo() != null && !house.getRoomNo().equals(oldHouse.getRoomNo())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(oldHouse.getRoomNo());
            ccaiUpdateLog.setNewValue(house.getRoomNo());
            ccaiUpdateLog.setUpdateLog(String.format("【房间号】由{%s}改成{%s},【楼盘名】{%s},【栋座名】{%s}"
                    , oldHouse.getRoomNo(), house.getRoomNo(),estatePo.getEstateName(),buildingPo.getBuildingName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }

    public void addBuildingBatchTransfer(List<BuildingPo> buildingPoList, EstatePo estate, EstatePo oldEstate) {
        if (estate.getCertName() == null) {
            estate.setCertName("");
        }
        if (oldEstate.getCertName() == null) {
            oldEstate.setCertName("");
        }
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        for (BuildingPo building : buildingPoList) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setBuildingID(building.getBuildingID());
            ccaiUpdateLog.setOldValue(building.getBuildingName());
            ccaiUpdateLog.setNewValue(building.getBuildingName());
            ccaiUpdateLog.setUpdateLog(String.format("【转移】【楼盘产证名】由{%s}改成{%s},【楼盘名】由{%s}改成{%s}"
                    , oldEstate.getCertName(), estate.getCertName(), oldEstate.getEstateName(), estate.getEstateName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }


    public void addHouseBatchTransfer(List<HousePo> housePoList, EstatePo estate, EstatePo oldEstate, BuildingPo building, BuildingPo oldBuilding) {
        if (estate.getCertName() == null) {
            estate.setCertName("");
        }
        if (oldEstate.getCertName() == null) {
            oldEstate.setCertName("");
        }
        if (building.getCertName() == null) {
            building.setCertName("");
        }
        if (oldBuilding.getCertName() == null) {
            oldBuilding.setCertName("");
        }
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        for (HousePo house : housePoList) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(house.getRoomNo());
            ccaiUpdateLog.setNewValue(house.getRoomNo());
            ccaiUpdateLog.setUpdateLog(String.format("【转移】【楼盘产证名】由{%s}改成{%s},【楼盘名】由{%s}改成{%s},【栋座产证名】由{%s}改成{%s},【栋座名】由{%s}改成{%s}"
                    , oldEstate.getCertName(), estate.getCertName(), oldEstate.getEstateName(), estate.getEstateName()
                    , oldBuilding.getCertName(), building.getCertName(), oldBuilding.getBuildingName(), building.getBuildingName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }


    public void addHouseMerge(HousePo house, HousePo oldHouse,EstatePo estatePo,BuildingPo buildingPo) {
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        if(house.getHouseRightName() == null)
        {
            house.setHouseRightName("");
        }
        if(oldHouse.getHouseRightName() == null)
        {
            oldHouse.setHouseRightName("");
        }
        if (!house.getHouseRightName().equals(oldHouse.getHouseRightName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(oldHouse.getHouseRightName());
            ccaiUpdateLog.setNewValue(house.getHouseRightName());
            ccaiUpdateLog.setUpdateLog(String.format("【合并】【房号产证名】由{%s}改成{%s},【楼盘名】{%s},【栋座名】{%s}",
                    oldHouse.getHouseRightName(), house.getHouseRightName(),estatePo.getEstateName(),buildingPo.getBuildingName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        } else if (StringUtils.isEmpty(oldHouse.getHouseRightName()) &&  house.getRoomNo() != null && !house.getRoomNo().equals(oldHouse.getRoomNo())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(oldHouse.getRoomNo());
            ccaiUpdateLog.setNewValue(house.getRoomNo());
            ccaiUpdateLog.setUpdateLog(String.format("【合并】【房间号】由{%s}改成{%s},【楼盘名】{%s},【栋座名】{%s}"
                    , oldHouse.getRoomNo(), house.getRoomNo(),estatePo.getEstateName(),buildingPo.getBuildingName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }
    /**
     * 批量插入
     */
    private void batchInsert(List<CCAIUpdateLog> list) {
        if (!CollectionUtils.isEmpty(list)) {
            ccaiUpdateMapper.batchInsert(list);
        }
    }

    /**
     * 插入
     */
    private void insert(CCAIUpdateLog info) {
        ccaiUpdateMapper.insert(info);
    }
}