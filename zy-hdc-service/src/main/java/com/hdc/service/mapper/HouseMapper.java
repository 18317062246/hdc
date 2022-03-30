package com.hdc.service.mapper;

import com.hdc.entity.po.criteria.BatchTransferHouseCriteria;
import com.hdc.entity.po.criteria.HouseByThirdCriteria;
import com.hdc.entity.po.criteria.HouseCriteria;
import com.hdc.entity.po.criteria.UniqueHouseNoCriteria;
import com.hdc.entity.po.enumItem.ORMEnumItemIDPo;
import com.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.hdc.entity.po.house.*;
import com.hdc.entity.po.third.HouseByThirdPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * 房间
 * */
@Repository
public interface HouseMapper {
     List<String> isContractProperty(@Param("houseIDs") List<Long> houseIDs, @Param("buildingIDs") List<Long> buildingIDs);

     /**
      * 根据栋座id 锁定下面所有房间
      */
     Integer lockHouseByBuildingId(Long buildingId);

     HousePo getById(Long buildingId);

     Integer updateById(HousePo po);

     /**
      * 分页查询
      */
     List<HousePo> searchByCriteria(HouseCriteria criteria);


     /**
      * 根据查询条件查询房间信息 不分页
      */
     List<HousePo> searchHouseByEstateId(HouseCriteria criteria);

     /**
      * 添加house
      */
     Long insert(HousePo po);

     /**
      * 批量生成房间
      */
     List<Integer> batchGenerateHouse(GenerateHousePo po);

     /**
      * 删除房间
      */
     Integer deleteHouse(@Param("ids") List<Long> list, @Param("userName") String userName, @Param("userNo") String userNo);

     /**
      * 批量锁定房间
      */
     Integer batchSetLockHouse(@Param("isLock") Boolean isLock, @Param("houseIds") List<Long> houseIds);

     /**
      * 批量设置一手房源
      */
     Integer batchSetIsNewHouse(@Param("houseIds") List<Long> houseIds);

     /**
      * 批量转移房间
      */
     Integer batchTransferHouse(BatchTransferHouseCriteria creteria);

     /**
      * 合并房间
      */
     Integer mergeHouse(@Param("houseID") Long houseid, @Param("originBuildingId") Long originBuildingId, @Param("estateID") int estateID);

     /**
      * 验证房号是否唯一
      */
     Integer isUniqueHouseNo(UniqueHouseNoCriteria creteria);


     /**
      * 关联户型图
      */
     Integer setHouseTypeImgLink(@Param("houseIds") List<Long> houseIDs, @Param("houseTypeImgID") Long houseTypeImgID, @Param("marketLevel") Byte marketLevel);


     /**
      * 取消户型图关联
      */
     Integer cancelHouseTypeImgLink(@Param("houseIDs") List<Long> houseIDs, @Param("houseTypeImgID") Long houseTypeImgID, @Param("marketLevel") Byte marketLevel);

     /**
      * 关联户型图
      */
     Integer cancelHouseTypeImgLink(@Param("houseIds") List<Long> houseIDs);

     /**
      * 查看关联户型图
      */
     List<EstateHouseTypeImgPo> viewHouseTypeImgLink(Long houseId);

     /**
      * 批量修改房间信息
      */
     Integer batchUpdateHouseInfo(BatchUpdateHousePo po);


     /**
      * 根据房间映射表查询栋座信息
      */
     ORMHouseIDPo getOrmHouseId(String keyid);

     /**
      * 根据keyid 获取参数id
      */
     ORMEnumItemIDPo getORMEnumItemID(String keyid);

     /**
      * 根据keyid集合 获取映射信息
      */
     List<ORMHouseIDPo> getORMHouseIDByKeyIds(@Param("houseIds") List<Long> list);

     /**
      * 根据keyid集合 获取映射信息
      */
     List<ORMHouseIDPo> getOrmHouseIds(@Param("aPlusIDs") List<String> list);

     /**
      * 根据houseid 获取keyid
      */
     ORMHouseIDPo getORMHouseAPlusID(Long houseId);

     /**
      * CCAI回写面积 锁定房间
      */
     Integer updateAreaAndLockHouse(@Param("houseID") Long houseId, @Param("buildingArea") BigDecimal buildingArea, @Param("actualArea") BigDecimal actualArea);

     /**
      * 批量获取houseid
      */
     List<Long> getBatchHouseId(@Param("idType") String idType, @Param("idCount") Integer idCount);

     /**
      * 根据房间id获取关联户型图，返回EST_HouseTypeImg类型
      */
     List<HouseTypeImgPo> getHouseTypeImgs(Long houseId);

     List<HouseByThirdPo> getHousesByThird(HouseByThirdCriteria criteria);


     /**
      * 获取栋座下的所有房源的单元名
      */
     List<String> getUnitNamesByBuildingId(Long buildingId);
}