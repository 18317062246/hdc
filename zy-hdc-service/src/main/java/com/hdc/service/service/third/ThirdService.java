package com.hdc.service.service.third;

import com.alibaba.fastjson.JSONObject;
import com.centaline.aplus.securitycenter.user.dto.LoginUserRpcDto;
import com.github.pagehelper.PageInfo;
import com.hdc.apidubbo.dto.HdcResultCode;
import com.hdc.apidubbo.dto.request.HdcAddSimpleEstateRequest;
import com.hdc.apidubbo.dto.request.HdcGetHouseByHouseKeyIdRequest;
import com.hdc.apidubbo.dto.request.HdcGetHousesByCriteriaRequest;
import com.hdc.apidubbo.dto.request.HdcLockHouseRequest;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcHouseResponse;
import com.hdc.apidubbo.dto.response.HdcHouseByThirdResponse;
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
import com.hdc.service.dao.baseInfo.BusinessZoneDao;
import com.hdc.service.dao.baseInfo.DistrictDao;
import com.hdc.service.dao.baseInfo.GscopeDao;
import com.hdc.service.dao.estate.BuildingDao;
import com.hdc.service.dao.estate.EstateDao;
import com.hdc.service.dao.estate.HouseDao;
import com.hdc.service.service.baseInfo.OperationLogService;
import com.hdc.service.utils.AuthUserUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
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
    @Autowired
    private AuthUserUtils authUserUtils;


    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public HdcApiDataResult<Boolean> lockHouse(HdcLockHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getAToken())) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token不能为空!", false);
            }
            LoginUserRpcDto loginUserRpcDto= authUserUtils.getAplusUserInfo(request.getAToken());
            if (loginUserRpcDto==null) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token 无效!", false);
            }
            if (StringUtils.isEmpty(request.getHouseKeyId()) || request.getActualArea() == null) {
                return HdcApiDataResult.Fail(0x00000001, "房间请求参数错误!", false);
            }
            ORMHouseIDPo houseormid = houseDao.getOrmHouseId(request.getHouseKeyId());
            if (houseormid == null) {
                return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", false);
            }
            HousePo house = houseDao.getById(houseormid.getHouseID());
            if (house == null) {
                return HdcApiDataResult.Fail(0x00000005, "获取房间对象失败!", false);
            }
            EstatePo estate = estateDao.getById(house.getEstateID());
            if (estate == null) {
                return HdcApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", false);
            }
            BuildingPo building = buildingDao.getById(house.getBuildingID());
            if (building == null) {
                return HdcApiDataResult.Fail(0x00000002, "栋座未找到!", false);
            }
            BigDecimal actualArea = request.getActualArea() == null ? new BigDecimal(0) : request.getActualArea();
            Integer result = houseDao.updateCCAIAreaAndLockHouse(house.getHouseID(), request.getBuildingArea(), actualArea);
            if (result > -1) {
                String logDetail = String.format("CCAI回写%s-%s-%s 栋座下%s房面积信息并锁定房间。",
                        estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), house.getRoomNo());
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, loginUserRpcDto.getEmployeeName(), logDetail);

            }
            return HdcApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(),null);
        }
    }

    /**
     * 根据housekeyid 获取house信息
     */
    public HdcApiDataResult<HdcHouseResponse> getHouseByHouseKeyId(HdcGetHouseByHouseKeyIdRequest request) {
        try {
            if (StringUtils.isEmpty(request.getHousekeyid())) {
                return HdcApiDataResult.Fail(0x00000001, "房间请求参数错误!", null);
            }
            ORMHouseIDPo houseormid = houseDao.getOrmHouseId(request.getHousekeyid());
            if (houseormid == null) {
                return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", null);
            }
            HousePo house = houseDao.getById(houseormid.getHouseID());
            if (house == null) {
                return HdcApiDataResult.Fail(0x00000005, "获取房间对象失败!", null);
            }
            HdcHouseResponse result=new HdcHouseResponse();
            BeanUtils.copyProperties(house,request);
            return HdcApiDataResult.Success(result);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(),null);
        }
    }

    /**
     * 根据筛选条件获取house信息
     */
    public HdcApiDataResult<PageInfo<HdcHouseByThirdResponse>> getHousesByCriteria(HdcGetHousesByCriteriaRequest request) {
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
            PageInfo<HdcHouseByThirdResponse> result = houseDao.getHousesByThird(criteria);
            return HdcApiDataResult.Success(result);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(),null);
        }
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public HdcApiDataResult<Boolean> addSimpleEstate(HdcAddSimpleEstateRequest request) {
        try {
            if (StringUtils.isEmpty(request.getAToken())) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token不能为空!", false);
            }
            LoginUserRpcDto loginUserRpcDto= authUserUtils.getAplusUserInfo(request.getAToken());
            if (loginUserRpcDto==null) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token 无效!", false);
            }
            if (request.getDistrictID() == null || request.getGscopeID() == null || request.getZoneID() == null) {
                return HdcApiDataResult.Fail(0x00000001, "楼盘请求参数错误!", null);
            }
            EstatePo estate = new EstatePo();
            estate.setCityID(request.getCityId());
            estate.setDistrictID(request.getDistrictID());
            estate.setZoneID(request.getZoneID());
            estate.setGscopeID(request.getGscopeID());
            estate.setEstateName(request.getEstateName());
            estate.setCreateUserName(loginUserRpcDto.getEmployeeName());
            estate.setCreateUserNo(loginUserRpcDto.getEmployeeNo());
            estate.setIsBigEstate(request.getIsBigEstate());
            estate.setCreateTime(new Date());
            estate.setMarketLevel(Byte.parseByte(MarketLevelEnum.XinFang.getValue().toString()));
            Integer i = estateDao.existsEstate(estate.getCityID(), estate.getDistrictID(), estate.getEstateName(), estate.getEstateID());
            if (i > 0) {
                return HdcApiDataResult.Fail(0x00000003, "楼盘名已存在!", null);
            }
            DistrictPo district = districtDao.getById(estate.getDistrictID());
            if (district == null) {
                return HdcApiDataResult.Fail(0x00000001, "行政区未找到", null);
            }
            BusinessZonePo zone = businessZoneDao.getById(estate.getZoneID());
            if (zone == null) {
                return HdcApiDataResult.Fail(0x00000001, "地理片区未找到", null);
            }
            GscopePo gscope = gscopeDao.getById(estate.getGscopeID());
            if (gscope == null) {
                return HdcApiDataResult.Fail(0x00000001, "板块未找到", null);
            }
            EstatePo result = estateDao.insert(estate);
            if (result.getEstateID() !=null && result.getEstateID() > 0) {
                String logDetail = String.format("从pms新增楼盘%s-%s - 城区名称: %s - 地理片区: %s - 板块:%s。",
                        estate.getEstateCode(), estate.getEstateName(), district.getDistrictName(), zone.getZoneName(), estate.getGscopeName());
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Estate, OpertionTypeEnum.Add, loginUserRpcDto.getEmployeeName(), logDetail);
            }
            return HdcApiDataResult.Success(result.getEstateID() > 0);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "JSON" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(),null);
        }
    }
}