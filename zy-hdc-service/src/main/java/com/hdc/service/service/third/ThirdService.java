package com.hdc.service.service.third;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.third.AddSimpleEstateRequest;
import com.hdc.entity.dto.request.third.GetHouseByHouseKeyIdRequest;
import com.hdc.entity.dto.request.third.GetHousesByCriteriaRequest;
import com.hdc.entity.dto.request.third.LockHouseRequest;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.MarketLevelEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.baseInfo.BusinessZonePo;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.po.baseInfo.GscopePo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.criteria.HouseByThirdCriteria;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.house.ORMHouseIDPo;
import com.hdc.entity.po.third.HouseByThirdPo;
import com.hdc.service.dao.baseInfo.BusinessZoneDao;
import com.hdc.service.dao.baseInfo.DistrictDao;
import com.hdc.service.dao.baseInfo.GscopeDao;
import com.hdc.service.dao.estate.BuildingDao;
import com.hdc.service.dao.estate.EstateDao;
import com.hdc.service.dao.estate.HouseDao;
import com.hdc.service.service.baseInfo.OperationLogService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * */
@Service
public class ThirdService {
    @Autowired
    private HouseDao houseDao;
    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private EstateDao estateDao;
    @Autowired
    private DistrictDao districtDao;
    @Autowired
    private GscopeDao gscopeDao;
    @Autowired
    private BusinessZoneDao businessZoneDao;
    @Autowired
    private OperationLogService operationLogService;


    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public Boolean lockHouse(LockHouseRequest request) {

        if (StringUtils.isEmpty(request.getHouseKeyId()) || request.getActualArea() == null) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        ORMHouseIDPo houseormid = houseDao.getOrmHouseId(request.getHouseKeyId());
        if (houseormid == null) {
            throw new RuntimeException(ResultCode.HouseORMNotFound.getCode().toString());
        }
        HousePo house = houseDao.getById(houseormid.getHouseID());
        if (house == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(house.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(house.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        BigDecimal actualArea = request.getActualArea() == null ? new BigDecimal(0) : request.getActualArea();
        Integer result = houseDao.updateCCAIAreaAndLockHouse(house.getHouseID(), request.getBuildingArea(), actualArea);
        if (result > -1) {
            String logDetail = String.format("CCAI回写%s-%s-%s 栋座下%s房面积信息并锁定房间。",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), house.getRoomNo());
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, request.getUserName(), logDetail);

        }
        return result > -1;
    }

    /**
     * 根据housekeyid 获取house信息
     */
    public HousePo getHouseByHouseKeyId(GetHouseByHouseKeyIdRequest request) {

        if (StringUtils.isEmpty(request.getHousekeyid())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        ORMHouseIDPo houseormid = houseDao.getOrmHouseId(request.getHousekeyid());
        if (houseormid == null) {
            throw new RuntimeException(ResultCode.HouseORMNotFound.getCode().toString());
        }
        HousePo house = houseDao.getById(houseormid.getHouseID());
        if (house == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        return house;
    }

    /**
     * 根据筛选条件获取house信息
     */
    public PageInfo<HouseByThirdPo> getHousesByCriteria(GetHousesByCriteriaRequest request) {
        if (request.getPageSize() > 20) {
            request.setPageSize(20);
        }
        HouseByThirdCriteria criteria = new HouseByThirdCriteria();
        criteria.setPageSize(request.getPageSize());
        criteria.setPageIndex(request.getPageIndex());
        criteria.setBuildingName(request.getBuildingName());
        criteria.setHouseCode(request.getHouseCode());
        criteria.setRoomNo(request.getRoomNo());
        criteria.setEstateName(request.getEstateName());
        PageInfo<HouseByThirdPo> result = houseDao.getHousesByThird(criteria);
        return result;
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public Boolean addSimpleEstate(AddSimpleEstateRequest request) {
        if (request.getDistrictID() == null || request.getGscopeID() == null || request.getZoneID() == null) {
            throw new RuntimeException(ResultCode.EstateParameterError.getCode().toString());
        }
        EstatePo estate = new EstatePo();
        estate.setCityID(request.getCityId());
        estate.setDistrictID(request.getDistrictID());
        estate.setZoneID(request.getZoneID());
        estate.setGscopeID(request.getGscopeID());
        estate.setEstateName(request.getEstateName());
        estate.setCreateUserName(request.getUserName());
        estate.setCreateUserNo(request.getUserNo());
        estate.setCreateTime(new Date());
        estate.setMarketLevel(Byte.parseByte(MarketLevelEnum.XinFang.getValue().toString()));
        Integer i = estateDao.existsEstate(request.getCityId(), estate.getEstateName(), estate.getEstateID());
        if (i > 0) {
            throw new RuntimeException(ResultCode.EstateExists.getCode().toString());
        }
        DistrictPo district = districtDao.getById(estate.getDistrictID());
        if (district == null) {
            throw new RuntimeException(ResultCode.DistrictNotFound.getCode().toString());
        }
        BusinessZonePo zone = businessZoneDao.getById(estate.getZoneID());
        if (zone == null) {
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        GscopePo gscope = gscopeDao.getById(estate.getGscopeID());
        if (gscope == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }
        EstatePo result = estateDao.insert(estate);
        if (result.getEstateID() > 0) {
            String logDetail = String.format("从pms新增楼盘%s-%s - 城区名称: %s - 地理片区: %s - 板块:%s。",
                    estate.getEstateCode(), estate.getEstateName(), district.getDistrictName(), zone.getZoneName(), estate.getGscopeName());
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Estate, OpertionTypeEnum.Add, request.getUserName(), logDetail);

        }
        return result.getEstateID() > 0;
    }
}
