package com.hdc.service.service.third;

import com.alibaba.fastjson.JSONObject;
import com.hdc.entity.constants.HDCEnumConstants;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.estate.GetEstateImgReguest;
import com.hdc.entity.dto.request.third.*;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.building.ORMBuildingID;
import com.hdc.entity.po.criteria.EnumItemCriteria;
import com.hdc.entity.po.criteria.HouseCriteria;
import com.hdc.entity.po.criteria.UniqueHouseNoCriteria;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.ORMEnumItemIDPo;
import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.estate.EstateMappingPlusIDPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.house.BatchUpdateHousePo;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.house.HouseTypeImgPo;
import com.hdc.entity.po.house.ORMHouseIDPo;
import com.hdc.entity.po.third.HouseTypeImgThirdPo;
import com.hdc.service.dao.baseInfo.EnumItemDao;
import com.hdc.service.dao.baseInfo.RecycleBinDao;
import com.hdc.service.dao.estate.BuildingDao;
import com.hdc.service.dao.estate.EstateDao;
import com.hdc.service.dao.estate.HouseDao;
import com.hdc.service.service.baseInfo.OperationLogService;
import com.hdc.utils.DataValidationUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A+服务
 * */
@Service
@Slf4j
public class A_Service {

    @Autowired
    private HouseDao houseDao;
    @Autowired
    private EnumItemDao enumItemDao;
    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private EstateDao estateDao;
    @Autowired
    private RecycleBinDao recycleBinDao;
    @Autowired
    private OperationLogService operationLogService;

    /**
     * A+新增房源的时候新增楼盘字典房间
     */
    public ApiDataResult<String> addHouse(A_AddHouseRequest request) {
        try {
            if (request.getModel() == null || StringUtils.isEmpty(request.getBuildingKeyId()) || StringUtils.isEmpty(request.getModel().getRoomNo())) {
                return ApiDataResult.Fail(0x00000001, "房间请求参数错误!", "00000000-0000-0000-0000-000000000000");
            }

            HousePo dto = new HousePo();
            BeanUtils.copyProperties(request.getModel(), dto);
            //根据栋座keyid 查找栋座id 和楼盘信息
            ORMBuildingID ormBuildingID = buildingDao.getOrmBuildingId(request.getBuildingKeyId());
            if (ormBuildingID == null) {
                return ApiDataResult.Fail(0x00000020, "找不到A+中对应的栋座！", "00000000-0000-0000-0000-000000000000");
            }

            //获取栋座类型对象（住宅）
            EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
            enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
            List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
            //获取栋座
            BuildingPo building = buildingDao.getById(ormBuildingID.getBuildingID());
            if (building == null) {
                return ApiDataResult.Fail(0x00000002, "栋座未找到!", "00000000-0000-0000-0000-000000000000");
            }
            //获取楼盘
            EstatePo estate = estateDao.getById(building.getEstateID());
            if (estate == null) {
                return ApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", "00000000-0000-0000-0000-000000000000");
            }
            dto.setEstateID(estate.getEstateID());
            dto.setBuildingID(building.getBuildingID());

            //根据栋座id和房间号 查询回收站是否存在 xupptodo
            List<String> rooms = new ArrayList<>();
            rooms.add(dto.getRoomNo());
            Boolean recyclees = recycleBinDao.isHouseExitsRecycle(dto.getBuildingID(), rooms);
            if (recyclees) {
                return ApiDataResult.Fail(0x00000002, "当前房间已存在回收站当中，无法新增!", "00000000-0000-0000-0000-000000000000");
            }

            //房号规则验证
            List<EnumItemPo> enumItemPos = listEnumItem.stream().filter(x -> x.getItemName().equals("住宅")).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(enumItemPos)) {
                if (enumItemPos.get(0).getItemID().equals(building.getBuildingType())) {

                    //获取房号规则系统参数
                    EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
                    roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
                    List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
                    List<EnumItemPo> roomNoRuleItem = roomNoRuleListEnumItem.stream().filter(x -> x.getItemID().equals(estate.getRoomNoRule())).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(roomNoRuleItem)) {
                        if ((dto.getIsSpecialRoomNo() != null && dto.getIsSpecialRoomNo())
                                && estate.getRoomNoRule() != null && estate.getRoomNoRule() != 0
                                && !StringUtils.isEmpty(roomNoRuleItem.get(0).getItemValue())
                                && !DataValidationUtils.isMatch(dto.getRoomNo(), roomNoRuleItem.get(0).getItemValue())) {
                            return ApiDataResult.Fail(0x00000003, "房号不正确!", "00000000-0000-0000-0000-000000000000");
                        }
                    }
                }
            }
            //验证房间号是否唯一
            UniqueHouseNoCriteria uniqueHouse = new UniqueHouseNoCriteria();
            uniqueHouse.setBuildingID(building.getBuildingID());
            uniqueHouse.setIncludedRoomNos(new ArrayList<>());
            uniqueHouse.getIncludedRoomNos().add(dto.getRoomNo());
            uniqueHouse.setUnitName(dto.getUnitName());
            uniqueHouse.setExcludedHouseIds(null);
            Integer isExists = houseDao.isUniqueHouseNo(uniqueHouse);
            if (isExists > 0) {
                return ApiDataResult.Fail(0x00000004, "房号在栋座范围内不唯一!", "00000000-0000-0000-0000-000000000000");
            }
            dto.setCreateUserNo(request.getUserNo());
            dto.setCreateUserName(request.getUserName());
            dto.setUpdateUserNo(request.getUserNo());
            dto.setUpdateUserName(request.getUserName());

            ORMEnumItemIDPo ormEnumItemIDPo = houseDao.getEunmItemId(request.getDirectionKeyId());
            if (ormEnumItemIDPo == null) {
                return ApiDataResult.Fail(0x00000015, "找不到A+中对应的朝向！", "00000000-0000-0000-0000-000000000000");
            }
            dto.setDirection(ormEnumItemIDPo.getItemID());
            HousePo result = houseDao.insert(dto);
            //写日志
            String logDetail = String.format("A+ 新增%s-%s-%s房间%s。", estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), dto.getRoomNo());
            if (result.getHouseID() != null && result.getHouseID() > 0) {
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Add, request.getUserName(), logDetail);

                ORMHouseIDPo houseKeyId = houseDao.getORMHouseAPlusID(result.getHouseID());
                if (houseKeyId != null) {
                    return ApiDataResult.Success(houseKeyId.getAPlusID());
                }
            }
            return ApiDataResult.Fail(ResultCode.Fail, "00000000-0000-0000-0000-000000000000");
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, "00000000-0000-0000-0000-000000000000");
        }
    }

    /**
     * A+根据房源keyid删除房间
     */
    public ApiDataResult<Boolean> deleteHouse(A_DeleteHouseRequest request) {
        try {
            if (CollectionUtils.isEmpty(request.getHouseKeyIds())) {
                return ApiDataResult.Fail(0x00000001, "房间请求参数错误!", false);
            }
            List<ORMHouseIDPo> houseormid = houseDao.getOrmHouseIds(request.getHouseKeyIds());
            if (CollectionUtils.isEmpty(houseormid)) {
                return ApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", false);
            }
            HouseCriteria houseCriteria = new HouseCriteria();
            houseCriteria.setIncludedHouseId(houseormid.stream().map(x -> x.getHouseID()).collect(Collectors.toList()));
            List<HousePo> houses = houseDao.searchHouseByEstateId(houseCriteria);
            if (CollectionUtils.isEmpty(houses)) {
                return ApiDataResult.Fail(0x00000005, "获取房间对象失败!", false);
            }
            EstatePo estate = estateDao.getById(houses.get(0).getEstateID());

            if (estate == null) {
                return ApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", false);
            }
            BuildingPo building = buildingDao.getById(houses.get(0).getBuildingID());
            if (building == null) {
                return ApiDataResult.Fail(0x00000002, "栋座未找到!", false);
            }
            List<String> logList = new ArrayList<>();
            houses.forEach(x -> {
                // 删除【楼盘编号】楼盘栋座单元房间号名称   例;删除 BJ0101联合大厦01栋01单元房间0101
                String logDetail = String.format("A+ 删除%s-%s-%s房间%s。", estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), x.getRoomNo());
                logList.add(logDetail);
            });
            Integer result = houseDao.deleteHouse(
                    houses.stream().map(x -> x.getHouseID()).collect(Collectors.toList()), request.getUserName(), request.getUserNo()
            );
            if (result > -1) {
                operationLogService.batchInsert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Delete, request.getUserName(), logList);
            }
            return ApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, false);
        }
    }

    /**
     * A+回写房间的建筑面积，实用面积
     */
    public ApiDataResult<Boolean> updateHouse(A_UpdateHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getHouseKeyId()) || StringUtils.isEmpty(request.getDirectionKeyId())) {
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

            ORMEnumItemIDPo ormEnumItemIDPo = houseDao.getEunmItemId(request.getDirectionKeyId());
            if (ormEnumItemIDPo == null) {
                return ApiDataResult.Fail(0x00000015, "找不到A+中对应的朝向！", false);
            }
            BatchUpdateHousePo batchUpdateHousePo = new BatchUpdateHousePo();
            batchUpdateHousePo.setActualArea(request.getActualArea());
            batchUpdateHousePo.setBuildingArea(request.getBuildingArea());
            batchUpdateHousePo.setHallNumber(request.getHallNumber());
            batchUpdateHousePo.setRoomNumber(request.getRoomNumber());
            batchUpdateHousePo.setToiletNumber(request.getToiletNumber());
            batchUpdateHousePo.setBalconyNumber(request.getBalconyNumber());
            batchUpdateHousePo.setDirection(ormEnumItemIDPo.getItemID());
            batchUpdateHousePo.setHouseIds(new ArrayList<>());
            batchUpdateHousePo.getHouseIds().add(house.getHouseID());

            Integer result = houseDao.batchUpdateHouse(batchUpdateHousePo);
            String logDetail = String.format("A+编辑%s-%s-%s 栋座下%s房面积信息回写。建筑面积:%s,%s室%s厅",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), house.getRoomNo(),
                    batchUpdateHousePo.getBuildingArea(), batchUpdateHousePo.getRoomNumber(), batchUpdateHousePo.getHallNumber());
            if (result > -1) {
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, request.getUserName(), logDetail);
            }
            return ApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, false);
        }
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public ApiDataResult<Boolean> lockHouse(A_LockHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getHouseKeyId()) || request.getBuildingArea() == null) {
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
            Integer result = houseDao.updateCCAIAreaAndLockHouse(house.getHouseID(), request.getBuildingArea(), request.getActualArea());
            String logDetail = String.format("CCAI回写%s-%s-%s 栋座下%s面积信息并锁定房间。",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), house.getRoomNo());
            if (result > -1) {
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, request.getUserName(), logDetail);
            }
            return ApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, false);
        }
    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    public ApiDataResult<List<HouseTypeImgThirdPo>> houseTypeImg(A_HouseTypeImgReguest request) {
        List<HouseTypeImgThirdPo> result = new ArrayList<>();
        try {
            List<HouseTypeImgPo> temp = null;
            if (!StringUtils.isEmpty(request.getEstateKeyId())) {
                EstateMappingPlusIDPo ormestate = estateDao.getOrmEstateId(request.getEstateKeyId());
                if (ormestate == null) {
                    return ApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", result);
                }
                temp = estateDao.getHouseTypeImgByEstateId(ormestate.getEstateID());
            }
            if (!StringUtils.isEmpty(request.getHouseKeyId())) {
                ORMHouseIDPo ormHouse = houseDao.getOrmHouseId(request.getHouseKeyId());
                if (ormHouse == null) {
                    return ApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", result);
                }
                temp = houseDao.getHouseTypeImgs(ormHouse.getHouseID());
            }
            if (temp == null) {
                return ApiDataResult.Success(result);
            }
            temp.forEach(x->{
                HouseTypeImgThirdPo pov=new HouseTypeImgThirdPo();
                BeanUtils.copyProperties(x, pov);
                result.add(pov);
            });
            return ApiDataResult.Success(result);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return ApiDataResult.Fail(ResultCode.Fail, result);
        }
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    public ApiDataResult<List<EstateImgPo>> getEstateImg(A_GetEstateImgReguest request) {
        if (request.getAPlusID() == null) {
            return ApiDataResult.Fail(0x00000001, "参数错误!", null);
        }
        return ApiDataResult.Success(estateDao.getEstateImgByAPlusID(request.getAPlusID()));
    }
}