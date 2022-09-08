package com.hdc.service.service.third;

import com.alibaba.fastjson.JSONObject;
import com.hdc.apidubbo.dto.HdcResultCode;
import com.hdc.apidubbo.dto.request.*;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.hdc.entity.constants.HDCEnumConstants;
import com.hdc.entity.po.criteria.EnumItemCriteria;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstateMappingPlusIDPo;
import com.hdc.entity.po.house.*;
import com.hdc.service.dao.baseInfo.EnumItemDao;
import com.hdc.service.dao.estate.BuildingDao;
import com.hdc.service.dao.estate.BuildingFloorDao;
import com.hdc.service.dao.estate.EstateDao;
import com.hdc.service.dao.estate.HouseDao;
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