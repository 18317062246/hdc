package com.hdc.service.service.third;

import com.hdc.entity.constants.HDCEnumConstants;
import com.hdc.entity.dto.ResultCode;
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
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.estate.EstateTypeImgPo;
import com.hdc.entity.po.house.HousePo;
import com.hdc.entity.po.house.ORMHouseIDPo;
import com.hdc.service.dao.baseInfo.EnumItemDao;
import com.hdc.service.dao.baseInfo.RecycleBinDao;
import com.hdc.service.dao.estate.BuildingDao;
import com.hdc.service.dao.estate.EstateDao;
import com.hdc.service.dao.estate.HouseDao;
import com.hdc.service.service.baseInfo.OperationLogService;
import com.hdc.utils.DataValidationUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * A+服务
 * */
@Service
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
    public String addHouse(A_AddHouseRequest request) {
        if (request.getModel() == null || StringUtils.isEmpty(request.getBuildingKeyId()) || StringUtils.isEmpty(request.getModel().getRoomNo())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }

        //根据栋座keyid 查找栋座id 和楼盘信息
        ORMBuildingID ormBuildingID = buildingDao.getOrmBuildingId(request.getBuildingKeyId());
        if (ormBuildingID == null) {
            throw new RuntimeException(ResultCode.BuildingORMNotFound.getCode().toString());
        }

        HousePo dto = request.getModel();
        //获取栋座类型对象（住宅）
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
        //获取栋座
        BuildingPo building = buildingDao.getById(ormBuildingID.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        //获取楼盘
        EstatePo estate = estateDao.getById(building.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        dto.setEstateID(estate.getEstateID());
        dto.setBuildingID(building.getBuildingID());

        //根据栋座id和房间号 查询回收站是否存在 xupptodo
//        var recyclees = recycleBinDao.isHouseExitsRecycle(dto.BuildingID, new List<string>() { dto.RoomNo });
//        if (recyclees)
//        {
//            return ApiResult.Fail<Guid>(ErrorCode.HouseInRecycleMsg, ErrorCode.HouseInRecycle);
//        }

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
                        throw new RuntimeException(ResultCode.HouseNoError.getCode().toString());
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
            throw new RuntimeException(ResultCode.HouseUniqueHouseNo.getCode().toString());
        }
        dto.setCreateUserNo(request.getUserNo());
        dto.setCreateUserName(request.getUserName());
        dto.setUpdateUserNo(request.getUserNo());
        dto.setUpdateUserName(request.getUserName());

        ORMEnumItemIDPo ormEnumItemIDPo = houseDao.getEunmItemId(request.getDirectionKeyId());
        if (ormEnumItemIDPo == null) {
            throw new RuntimeException(ResultCode.HouseDirectionNotFound.getCode().toString());
        }
        dto.setDirection(ormEnumItemIDPo.getItemID());
        HousePo result = houseDao.insert(dto);
        //写日志
        String logDetail = String.format("A+ 新增%s-%s-%s房间%s。", estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), dto.getRoomNo());
        if (result.getHouseID() != null && result.getHouseID() > 0) {
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Add, request.getUserName(), logDetail);

            ORMHouseIDPo houseKeyId = houseDao.getORMHouseAPlusID(result.getHouseID());
            if (houseKeyId != null) {
                return houseKeyId.getAPlusID();
            }

        }
        return "00000000-0000-0000-0000-000000000000";
    }

    /**
     * A+根据房源keyid删除房间
     */
    public Boolean deleteHouse(A_DeleteHouseRequest request) {
        if (CollectionUtils.isEmpty(request.getHouseKeyIds())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        List<ORMHouseIDPo> houseormid = houseDao.getOrmHouseIds(request.getHouseKeyIds());
        if (CollectionUtils.isEmpty(houseormid)) {
            throw new RuntimeException(ResultCode.HouseORMNotFound.getCode().toString());
        }
        HouseCriteria houseCriteria = new HouseCriteria();
        houseCriteria.setIncludedHouseId(houseormid.stream().map(x -> x.getHouseID()).collect(Collectors.toList()));
        List<HousePo> houses = houseDao.searchHouseByEstateId(houseCriteria);
        if (CollectionUtils.isEmpty(houses)) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(houses.get(0).getEstateID());

        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(houses.get(0).getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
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
        return result > -1;
    }

    /**
     * A+回写房间的建筑面积，实用面积
     */
    public Boolean updateHouse(A_UpdateHouseRequest request) {
        return false;
    }

    /**
     * A+/CCAI回写建筑面积，锁定房间
     */
    public Boolean lockHouse(A_LockHouseRequest request) {
        return false;
    }


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    public List<EstateTypeImgPo> houseTypeImg(A_HouseTypeImgReguest request) {
        return null;
    }
}
