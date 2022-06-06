package com.hdc.service.service.third;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ApiDataResult;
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
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;

/**
 * ThirdService
 * */
@Service
@Slf4j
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
    public ApiDataResult<Boolean> lockHouse(LockHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getHouseKeyId()) || request.getActualArea() == null) {
                return ApiDataResult.Fail(0x00000001, "房间请求参数错误!", false);
            }
            ORMHouseIDPo houseormid = houseDao.getOrmHouseId(request.getHouseKeyId());
            if (houseormid == null) {
                return ApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", false);
            }
            HousePo house = houseDao.getById(houseormid.getHouseID());
            if (house == null) {
                return ApiDataResult.Fail(0x00000005, "获取房间对象失败!", false);
            }
            EstatePo estate = estateDao.getById(house.getEstateID());
            if (estate == null) {
                return ApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", false);
            }
            BuildingPo building = buildingDao.getById(house.getBuildingID());
            if (building == null) {
                return ApiDataResult.Fail(0x00000002, "栋座未找到!", false);
            }
            BigDecimal actualArea = request.getActualArea() == null ? new BigDecimal(0) : request.getActualArea();
            Integer result = houseDao.updateCCAIAreaAndLockHouse(house.getHouseID(), request.getBuildingArea(), actualArea);
            if (result > -1) {
                String logDetail = String.format("CCAI回写%s-%s-%s 栋座下%s房面积信息并锁定房间。",
                        estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), house.getRoomNo());
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, request.getUserName(), logDetail);

            }
            return ApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, null);
        }
    }

    /**
     * 根据housekeyid 获取house信息
     */
    public ApiDataResult<HousePo> getHouseByHouseKeyId(GetHouseByHouseKeyIdRequest request) {
        try {
            if (StringUtils.isEmpty(request.getHousekeyid())) {
                return ApiDataResult.Fail(0x00000001, "房间请求参数错误!", null);
            }
            ORMHouseIDPo houseormid = houseDao.getOrmHouseId(request.getHousekeyid());
            if (houseormid == null) {
                return ApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", null);
            }
            HousePo house = houseDao.getById(houseormid.getHouseID());
            if (house == null) {
                return ApiDataResult.Fail(0x00000005, "获取房间对象失败!", null);
            }
            return ApiDataResult.Success(house);

        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(0x00000005, "获取房间对象失败!", null);
        }
    }

    /**
     * 根据筛选条件获取house信息
     */
    public ApiDataResult<PageInfo<HouseByThirdPo>> getHousesByCriteria(GetHousesByCriteriaRequest request) {
        try {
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
            return ApiDataResult.Success(result);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, null);
        }
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public ApiDataResult<Boolean> addSimpleEstate(AddSimpleEstateRequest request) {
        try {
            if (request.getDistrictID() == null || request.getGscopeID() == null || request.getZoneID() == null) {
                return ApiDataResult.Fail(0x00000001, "楼盘请求参数错误!", null);
            }
            EstatePo estate = new EstatePo();
            estate.setCityID(request.getCityId());
            estate.setDistrictID(request.getDistrictID());
            estate.setZoneID(request.getZoneID());
            estate.setGscopeID(request.getGscopeID());
            estate.setEstateName(request.getEstateName());
            estate.setCreateUserName(request.getUserName());
            estate.setCreateUserNo(request.getUserNo());
            estate.setIsBigEstate(request.getBigEstate());
            estate.setCreateTime(new Date());
            estate.setMarketLevel(Byte.parseByte(MarketLevelEnum.XinFang.getValue().toString()));
            Integer i = estateDao.existsEstate(estate.getCityID(), estate.getDistrictID(), estate.getEstateName(), estate.getEstateID(),estate.getIsBigEstate());
            if (i > 0) {
                return ApiDataResult.Fail(0x00000003, "楼盘名已存在!", null);
            }
            DistrictPo district = districtDao.getById(estate.getDistrictID());
            if (district == null) {
                return ApiDataResult.Fail(0x00000001, "行政区未找到", null);
            }
            BusinessZonePo zone = businessZoneDao.getById(estate.getZoneID());
            if (zone == null) {
                return ApiDataResult.Fail(0x00000001, "地理片区未找到", null);
            }
            GscopePo gscope = gscopeDao.getById(estate.getGscopeID());
            if (gscope == null) {
                return ApiDataResult.Fail(0x00000001, "板块未找到", null);
            }
            EstatePo result = estateDao.insert(estate);
            if (result.getEstateID() !=null && result.getEstateID() > 0) {
                String logDetail = String.format("从pms新增楼盘%s-%s - 城区名称: %s - 地理片区: %s - 板块:%s。",
                        estate.getEstateCode(), estate.getEstateName(), district.getDistrictName(), zone.getZoneName(), estate.getGscopeName());
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Estate, OpertionTypeEnum.Add, request.getUserName(), logDetail);
            }
            return ApiDataResult.Success(result.getEstateID() > 0);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, null);
        }
    }
}