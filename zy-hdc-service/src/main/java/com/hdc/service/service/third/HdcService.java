package com.hdc.service.service.third;

import com.alibaba.fastjson.JSONObject;
import com.centaline.aplus.securitycenter.user.dto.LoginUserRpcDto;
import com.hdc.apidubbo.dto.HdcResultCode;
import com.hdc.apidubbo.dto.request.*;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcEstateImgResponse;
import com.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.hdc.entity.constants.HDCEnumConstants;
import com.hdc.entity.constants.StringConstants;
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
import com.hdc.entity.po.house.*;
import com.hdc.service.dao.baseInfo.EnumItemDao;
import com.hdc.service.dao.baseInfo.RecycleBinDao;
import com.hdc.service.dao.estate.BuildingDao;
import com.hdc.service.dao.estate.BuildingFloorDao;
import com.hdc.service.dao.estate.EstateDao;
import com.hdc.service.dao.estate.HouseDao;
import com.hdc.service.service.baseInfo.OperationLogService;
import com.hdc.service.utils.AuthUserUtils;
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
public class HdcService {

    @Autowired
    private HouseDao houseDao;
    @Autowired
    private EnumItemDao enumItemDao;
    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private BuildingFloorDao buildingFloorDao;
    @Autowired
    private EstateDao estateDao;
    @Autowired
    private RecycleBinDao recycleBinDao;
    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private AuthUserUtils authUserUtils;

    /**
     * A+新增房源的时候新增楼盘字典房间
     */
    public HdcApiDataResult<String> addHouse(HdcAddHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getAToken())) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token不能为空!", "00000000-0000-0000-0000-000000000000");
            }
            if (request.getModel() == null || StringUtils.isEmpty(request.getBuildingKeyId()) || StringUtils.isEmpty(request.getModel().getRoomNo())) {
                return HdcApiDataResult.Fail(0x00000001, "房间请求参数错误!", "00000000-0000-0000-0000-000000000000");
            }
            LoginUserRpcDto loginUserRpcDto = authUserUtils.getAplusUserInfo(request.getAToken());
            if (loginUserRpcDto == null) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token 无效!", "00000000-0000-0000-0000-000000000000");
            }
            HousePo dto = new HousePo();
            BeanUtils.copyProperties(request.getModel(), dto);
            //根据栋座keyid 查找栋座id 和楼盘信息
            ORMBuildingID ormBuildingID = buildingDao.getOrmBuildingId(request.getBuildingKeyId());
            if (ormBuildingID == null) {
                return HdcApiDataResult.Fail(0x00000020, "找不到A+中对应的栋座！", "00000000-0000-0000-0000-000000000000");
            }

            //获取栋座类型对象（住宅）
            EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
            enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
            List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
            //获取栋座
            BuildingPo building = buildingDao.getById(ormBuildingID.getBuildingID());
            if (building == null) {
                return HdcApiDataResult.Fail(0x00000002, "栋座未找到!", "00000000-0000-0000-0000-000000000000");
            }
            //获取楼盘
            EstatePo estate = estateDao.getById(building.getEstateID());
            if (estate == null) {
                return HdcApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", "00000000-0000-0000-0000-000000000000");
            }
            dto.setEstateID(estate.getEstateID());
            dto.setBuildingID(building.getBuildingID());

            //根据栋座id和房间号 查询回收站是否存在 xupptodo
            List<String> rooms = new ArrayList<>();
            rooms.add(dto.getRoomNo());
            Boolean recyclees = recycleBinDao.isHouseExitsRecycle(dto.getBuildingID(), rooms);
            if (recyclees) {
                return HdcApiDataResult.Fail(0x00000002, "当前房间已存在回收站当中，无法新增!", "00000000-0000-0000-0000-000000000000");
            }

            //房号规则验证
            List<EnumItemPo> enumItemPos = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.ZHU_ZHAI)).collect(Collectors.toList());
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
                            return HdcApiDataResult.Fail(0x00000003, "房号不正确!", "00000000-0000-0000-0000-000000000000");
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
                return HdcApiDataResult.Fail(0x00000004, "房号在栋座范围内不唯一!", "00000000-0000-0000-0000-000000000000");
            }
            dto.setCreateUserNo(loginUserRpcDto.getEmployeeNo());
            dto.setCreateUserName(loginUserRpcDto.getEmployeeName());
            dto.setUpdateUserNo(loginUserRpcDto.getEmployeeNo());
            dto.setUpdateUserName(loginUserRpcDto.getEmployeeName());

            ORMEnumItemIDPo ormEnumItemIDPo = houseDao.getEunmItemId(request.getDirectionKeyId());
            if (ormEnumItemIDPo == null) {
                return HdcApiDataResult.Fail(0x00000015, "找不到A+中对应的朝向！", "00000000-0000-0000-0000-000000000000");
            }
            dto.setDirection(ormEnumItemIDPo.getItemID());
            HousePo result = houseDao.insert(dto);
            //写日志
            String logDetail = String.format("A+ 新增%s-%s-%s房间%s。", estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), dto.getRoomNo());
            if (result.getHouseID() != null && result.getHouseID() > 0) {
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Add, loginUserRpcDto.getEmployeeName(), logDetail);

                ORMHouseIDPo houseKeyId = houseDao.getORMHouseAPlusID(result.getHouseID());
                if (houseKeyId != null) {
                    return HdcApiDataResult.Success(houseKeyId.getAPlusID());
                }
            }
            return HdcApiDataResult.Fail(HdcResultCode.Fail, "00000000-0000-0000-0000-000000000000");
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(), "00000000-0000-0000-0000-000000000000");
        }
    }

    /**
     * A+根据房源keyid删除房间
     */
    public HdcApiDataResult<Boolean> deleteHouse(HdcDeleteHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getAToken())) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token不能为空!", false);
            }
            LoginUserRpcDto loginUserRpcDto = authUserUtils.getAplusUserInfo(request.getAToken());
            if (loginUserRpcDto == null) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token 无效!", false);
            }
            if (CollectionUtils.isEmpty(request.getHouseKeyIds())) {
                return HdcApiDataResult.Fail(0x00000001, "房间请求参数错误!", false);
            }
            List<ORMHouseIDPo> houseormid = houseDao.getOrmHouseIds(request.getHouseKeyIds());
            if (CollectionUtils.isEmpty(houseormid)) {
                return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", false);
            }
            HouseCriteria houseCriteria = new HouseCriteria();
            houseCriteria.setIncludedHouseId(houseormid.stream().map(x -> x.getHouseID()).collect(Collectors.toList()));
            List<HousePo> houses = houseDao.searchHouseByEstateId(houseCriteria);
            if (CollectionUtils.isEmpty(houses)) {
                return HdcApiDataResult.Fail(0x00000005, "获取房间对象失败!", false);
            }
            EstatePo estate = estateDao.getById(houses.get(0).getEstateID());

            if (estate == null) {
                return HdcApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", false);
            }
            BuildingPo building = buildingDao.getById(houses.get(0).getBuildingID());
            if (building == null) {
                return HdcApiDataResult.Fail(0x00000002, "栋座未找到!", false);
            }
            List<String> logList = new ArrayList<>();
            houses.forEach(x -> {
                // 删除【楼盘编号】楼盘栋座单元房间号名称   例;删除 BJ0101联合大厦01栋01单元房间0101
                String logDetail = String.format("A+ 删除%s-%s-%s房间%s。", estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), x.getRoomNo());
                logList.add(logDetail);
            });
            Integer result = houseDao.deleteHouse(
                    houses.stream().map(x -> x.getHouseID()).collect(Collectors.toList()), loginUserRpcDto.getEmployeeName(), loginUserRpcDto.getEmployeeNo()
            );
            if (result > -1) {
                operationLogService.batchInsert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Delete, loginUserRpcDto.getEmployeeName(), logList);
            }
            return HdcApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(), false);
        }
    }

    /**
     * A+回写房间的建筑面积，实用面积
     */
    public HdcApiDataResult<Boolean> updateHouse(HdcUpdateHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getAToken())) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token不能为空!", false);
            }
            LoginUserRpcDto loginUserRpcDto = authUserUtils.getAplusUserInfo(request.getAToken());
            if (loginUserRpcDto == null) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token 无效!", false);
            }
            if (StringUtils.isEmpty(request.getHouseKeyId()) || StringUtils.isEmpty(request.getDirectionKeyId())) {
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

            ORMEnumItemIDPo ormEnumItemIDPo = houseDao.getEunmItemId(request.getDirectionKeyId());
            if (ormEnumItemIDPo == null) {
                return HdcApiDataResult.Fail(0x00000015, "找不到A+中对应的朝向！", false);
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
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, loginUserRpcDto.getEmployeeName(), logDetail);
            }
            return HdcApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(), false);
        }
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public HdcApiDataResult<Boolean> lockHouse(HdcLockHouseRequest request) {
        try {
            if (StringUtils.isEmpty(request.getAToken())) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token不能为空!", false);
            }
            LoginUserRpcDto loginUserRpcDto = authUserUtils.getAplusUserInfo(request.getAToken());
            if (loginUserRpcDto == null) {
                return HdcApiDataResult.Fail(0x00000001, "A+ Token 无效!", false);
            }
            if (StringUtils.isEmpty(request.getHouseKeyId()) || request.getBuildingArea() == null) {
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
            Integer result = houseDao.updateCCAIAreaAndLockHouse(house.getHouseID(), request.getBuildingArea(), request.getActualArea());
            String logDetail = String.format("CCAI回写%s-%s-%s 栋座下%s面积信息并锁定房间。",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), house.getRoomNo());
            if (result > -1) {
                operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, loginUserRpcDto.getEmployeeName(), logDetail);
            }
            return HdcApiDataResult.Success(result > -1);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(), false);
        }
    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    public HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> houseTypeImg(HdcHouseTypeImgReguest request) {
        List<HdcHouseTypeImgThirdResponse> result = new ArrayList<>();
        try {
            List<HouseTypeImgPo> temp = null;
            if (!StringUtils.isEmpty(request.getHouseKeyId())) {
                ORMHouseIDPo ormHouse = houseDao.getOrmHouseId(request.getHouseKeyId());
                if (ormHouse == null) {
                    return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", result);
                }
                temp = houseDao.getHouseTypeImgs(ormHouse.getHouseID());
            } else if (!StringUtils.isEmpty(request.getEstateKeyId())) {
                EstateMappingPlusIDPo ormestate = estateDao.getOrmEstateId(request.getEstateKeyId());
                if (ormestate == null) {
                    return HdcApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", result);
                }
                temp = estateDao.getHouseTypeImgByEstateId(ormestate.getEstateID());
            }
            if (temp == null) {
                return HdcApiDataResult.Success(result);
            }
            temp.forEach(x -> {
                HdcHouseTypeImgThirdResponse pov = new HdcHouseTypeImgThirdResponse();
                BeanUtils.copyProperties(x, pov);
                result.add(pov);
            });
            return HdcApiDataResult.Success(result);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(), null);
        }
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    public HdcApiDataResult<List<HdcEstateImgResponse>> getEstateImg(HdcGetEstateImgReguest request) {

        try {
            if (request.getAPlusID() == null) {
                return HdcApiDataResult.Fail(0x00000001, "参数错误!", null);
            }
            List<HdcEstateImgResponse> result = new ArrayList<>();
            List<EstateImgPo> temp = estateDao.getEstateImgByAPlusID(request.getAPlusID());
            if (temp == null) {
                return HdcApiDataResult.Success(result);
            }
            temp.forEach(x -> {
                HdcEstateImgResponse pov = new HdcEstateImgResponse();
                BeanUtils.copyProperties(x, pov);
                result.add(pov);
            });
            return HdcApiDataResult.Success(result);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(), null);
        }
    }

    /**
     * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
     **/
    public HdcApiDataResult<Boolean> updateBuildingAndFloorByHouseAPlusId(UpdateBuildingAndFloorByHouseAPlusIdRequest request) {
        ORMHouseIDPo ormHouseId = houseDao.getOrmHouseId(request.getHouseAPlusId());
        if (ormHouseId == null) {
            return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房间！", false);
        }
        HousePo housePo = houseDao.getById(ormHouseId.getHouseID());
        if (housePo == null) {
            return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房间！", false);
        }
        if (housePo.getFloorID() == null || housePo.getFloorID() ==0) {
            return HdcApiDataResult.Fail(0x00000015, "找不到房间楼层对应关系！", false);
        }
        if (housePo.getBuildingID() == null || housePo.getBuildingID() ==0) {
            return HdcApiDataResult.Fail(0x00000016, "找不到房间栋座对应关系！", false);
        }
        if (StringUtils.isEmpty(request.getStairType())) {
            request.setStairType(null);
        }
        if (StringUtils.isEmpty(request.getElectricityType())) {
            request.setElectricityType(null);
        }
        if (StringUtils.isEmpty(request.getWaterType())) {
            request.setWaterType(null);
        }
        UpdateBuildingAndFloorByHouseAPlusIdPo po = new UpdateBuildingAndFloorByHouseAPlusIdPo();
        BeanUtils.copyProperties(request, po);
        po.setFloorID(housePo.getFloorID());
        po.setBuildingID(housePo.getBuildingID());
        if (po.getFloorID() != null && po.getFloorID() > 0
                && !StringUtils.isEmpty(po.getElectricityType())
                && !StringUtils.isEmpty(po.getWaterType())) {
            buildingFloorDao.updateBuildingFloorElectricityAndWaterTypeForHouseId(po);
        }
        if (po.getBuildingID() != null && po.getBuildingID() > 0) {
            if (!StringUtils.isEmpty(request.getStairType())) {
                EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
                enumItemCriteria.setEnumName(HDCEnumConstants.STAIR_TYPE);
                List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
                List<Integer> enumItems = listEnumItem.stream()
                        .filter((x) -> x.getItemName().equals(request.getStairType()))
                        .map((y) -> y.getItemID())
                        .collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(enumItems)) {
                    po.setStairType(enumItems.get(0));
                }
            }
            if (po.getStairType() != null && po.getStairType() > 0) {
                buildingDao.updateBuildingStairTypeForHouseId(po);
            }
        }
        return HdcApiDataResult.Success(true);
    }
}