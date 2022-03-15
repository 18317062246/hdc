package com.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.po.building.BatchBuildingFloorPo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.criteria.BuildingCriteria;
import com.hdc.entity.po.criteria.EstateCriteria;
import com.hdc.entity.po.estate.*;
import com.hdc.entity.po.house.HouseTypeImgPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BuildingMapper;
import com.hdc.service.mapper.EnumItemMapper;
import com.hdc.service.mapper.EstateMapper;
import com.hdc.service.mapper.HouseMapper;
import com.hdc.utils.HdcStringUtils;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 楼盘
 */
@Component
@DS("hdc")
public class EstateDao implements IBaseDao<EstatePo, Integer> {
    @Resource
    private EstateMapper estateMapper;
    @Resource
    private BuildingMapper buildingMapper;
    @Resource
    private HouseMapper houseMapper;
    @Resource
    private EnumItemMapper enumItemMapper;

    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public EstatePo insert(EstatePo t) throws BadHanyuPinyinOutputFormatCombination {
        t.setCreateTime(new Date());
        t.setUpdateTime(new Date());
        t.setCityID(authUserUtils.getCurrentCityId());
        t.setCreateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setCreateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        //DB走下面的字段
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setEstateNameFullPY(HdcStringUtils.getPinyin(t.getEstateName()));
        t.setEstateNameFirstPY(HdcStringUtils.getFirstPinyin(t.getEstateName()));
        if (!StringUtils.isEmpty(t.getCertName())) {
            t.setCertNameFirstPY(HdcStringUtils.getFirstPinyin(t.getCertName()));
            t.setCertNameFullPY(HdcStringUtils.getPinyin(t.getCertName()));
        }
        Integer result = estateMapper.addEstate(t);
        t.setEstateID(result);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }

    @Override
    public Integer updateById(EstatePo t) throws BadHanyuPinyinOutputFormatCombination {
        t.setUpdateTime(new Date());
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setEstateNameFullPY(HdcStringUtils.getPinyin(t.getEstateName()));
        t.setEstateNameFirstPY(HdcStringUtils.getFirstPinyin(t.getEstateName()));
        if (!StringUtils.isEmpty(t.getCertName())) {
            t.setCertNameFirstPY(HdcStringUtils.getFirstPinyin(t.getCertName()));
            t.setCertNameFullPY(HdcStringUtils.getPinyin(t.getCertName()));
        }
        return estateMapper.updateById(t);
    }

    @Override
    public EstatePo getById(Integer integer) {
        return estateMapper.getById(integer);
    }


    /**
     * 删除楼盘到回收站
     */
    public Integer trashEstate(List<Integer> list) {
        return estateMapper.trashEstate(list, authUserUtils.getCurrentUserInfo().getUserName(), authUserUtils.getCurrentUserInfo().getUserNo());
    }

    /**
     * 删除楼盘
     */
    public Integer deleteEstate(List<Integer> list) {
        return estateMapper.deleteEstate(list, authUserUtils.getCurrentUserInfo().getUserName(), authUserUtils.getCurrentUserInfo().getUserNo());
    }

    /**
     * 批量转移楼盘区域
     */
    public Integer transferEstate(List<Integer> list, Integer gscopeID, Integer zoneID) {
        return estateMapper.transferEstate(list, gscopeID, zoneID);
    }

    /**
     * 判断楼盘是否存在
     */
    public Integer existsEstate(Integer districtID, String estateName, Integer estateId) {
        return estateMapper.existsEstate(authUserUtils.getCurrentCityId(), districtID, estateName, estateId);
    }

    /**
     * 分页查询
     */
    public PageInfo<EstatePo> searchByCriteria(EstateCriteria search) {
        search.setCityId(authUserUtils.getCurrentCityId());
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<EstatePo> resultList = estateMapper.searchByCriteria(search);
        PageInfo<EstatePo> pageResult = new PageInfo<EstatePo>(resultList);
        return pageResult;
    }

    /**
     * 根据楼盘code集合查询楼盘信息
     */
    public List<EstatePo> searchByEstateCode(EstateCriteria criteria) {
        criteria.setCityId(authUserUtils.getCurrentCityId());
        List<EstatePo> resultList = estateMapper.searchEstateByCode(criteria);
        return resultList;
    }

    /**
     * 根据楼盘id获取楼盘对应地铁线路 站点信息
     */
    public List<EstateStationPo> getEstateStationByEstateId(Integer estateId) {
        return estateMapper.getEstateStationByEstateId(estateId);
    }

    /**
     * 根据线路id 站点id获取地铁站点楼盘信息
     */
    public List<EstateStationPo> getEstateStationByLineId(Integer lineId, Integer stationId) {
        return estateMapper.getEstateStationByLineId(lineId, stationId);
    }

    /**
     * 根据楼盘id获取楼盘对应学校信息
     */
    public List<EstateSchoolPo> getEstateSchoolByEstateId(Integer estateId) {
        return estateMapper.getEstateSchoolByEstateId(estateId);
    }

    /**
     * 根据学校id获取楼盘对应学校信息
     */
    public List<EstateSchoolPo> getEstateSchoolBySchoolId(Integer schoolId) {
        return estateMapper.getEstateSchoolBySchoolId(schoolId);
    }

    /**
     * 根据学校id获取关联栋座的小区信息
     */
    public List<EstateSchoolPo> getBuildingEstateBySchoolId(Integer schoolId) {
        return estateMapper.getBuildingEstateBySchoolId(schoolId);
    }

    /**
     * 根据楼盘id获取行家楼盘 端口对应信息
     */
    public List<EstatePeerCompanyEstatePo> getPeerCompanyByEstateId(Integer estateId) {
        return estateMapper.getEstatePeerCompanyByEstateId(estateId);
    }

    /**
     * 根据keyid 获取houseid
     */
    public EstateMappingPlusIDPo getOrmEstateId(String keyId) {
        return estateMapper.getORMEstateID(keyId);
    }

    /**
     * 导入更新不一致楼层
     */
    public Integer batchEditBuildingFloor(List<BatchBuildingFloorPo> list) {
        return estateMapper.batchEditBuildingFloor(list);
    }

    /**
     * 批量添加楼盘图片
     */
    public Integer batchInsertEstateImg(Integer estateId, Integer imageType, List<EstateImgPo> list) {
        InsertEstateImgPo pos = new InsertEstateImgPo();
        pos.setEstateID(estateId);
        pos.setEstateImgs(list);
        pos.setImageType(imageType);
        pos.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        pos.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        if (CollectionUtils.isEmpty(list)) {
            return 0;
        }
        for (EstateImgPo po : pos.getEstateImgs()) {
            po.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
            po.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
            po.setCreateTime(new Date());
        }
        List<Integer> result = estateMapper.batchInsertEstateImg(pos);
        return result == null ? 0 : result.size();
    }

    /**
     * 替换现有户型图
     */
    @Transactional
    public Integer batchInsertHouseTypeImg(Integer estateId, List<HouseTypeImgPo> list) {
        List<Integer> houseTypeImgs = new ArrayList<>();
        if (!CollectionUtils.isEmpty(list)) {
            houseTypeImgs = list.stream().map(x -> x.getHouseTypeImgID()).collect(Collectors.toList());
        }
        List<Integer> result = null;
        estateMapper.deleteHouseTypeImg(estateId, houseTypeImgs, authUserUtils.getCurrentUserInfo().getUserName(), authUserUtils.getCurrentUserInfo().getUserNo());
        if (!CollectionUtils.isEmpty(list)) {
            InsertHouseTypeImgPo po = new InsertHouseTypeImgPo();
            po.setEstateID(estateId);
            po.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
            po.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
            po.setHouseTypeImgs(list);
            result = estateMapper.batchInsertHouseTypeImg(po);
            if (houseTypeImgs.size() != result.size()) {
                Throwable throwable = new Throwable("插入户型图数量异常 实际应为" + houseTypeImgs.size() + ",返回为:" + result.size());
                throw new RuntimeException(ResultCode.Fail.getCode().toString(), throwable);
            }
        }
        return result == null ? 0 : result.size();
    }

    /**
     * 根据楼盘id获取楼盘小区图片 栋座图片信息
     */
    public List<EstateImgPo> getEstateImgByEstateId(Integer estateId) {
        return estateMapper.getEstateImgByEstateId(estateId);
    }

    /**
     * 根据楼盘id获取户型图信息
     */
    public List<HouseTypeImgPo> getHouseTypeImgByEstateId(Integer estateId) {
        return estateMapper.getHouseTypeImgByEstateId(estateId);
    }

    /**
     * 计算栋座下房间数量
     */
    public Integer calcBuildingNumber(List<Integer> list) {
        return estateMapper.calcBuildingNumber(list);
    }

    /**
     * 校验导入楼盘数据
     */
    public Boolean checkImportEstate(List<ImportEstatePo> estatePos, Integer cityId) {
        if (CollectionUtils.isEmpty(estatePos)) {
            Throwable throwable = new Throwable("导入楼盘清洗数据，参数错误");
            throw new RuntimeException(ResultCode.Fail.getCode().toString(), throwable);
        }
        List<String> estateCodes = new ArrayList<>();
        for (ImportEstatePo po : estatePos) {
            if (!estateCodes.contains(po.getEstateCode())) {
                estateCodes.add(po.getEstateCode());
            }
        }
        //根据estatecode 集合查询楼盘
        EstateCriteria estateCriteria = new EstateCriteria();
        estateCriteria.setEstateCodes(estateCodes);
        estateCriteria.setCityId(cityId);
        List<EstatePo> estates = estateMapper.searchEstateByCode(estateCriteria);
        if (CollectionUtils.isEmpty(estates)) {
            return false;
        }

        //根据楼盘id 查询栋座信息
        BuildingCriteria buildingCriteria = new BuildingCriteria();
        buildingCriteria.setIncludedEstateId(estates.stream().map(x -> x.getEstateID()).collect(Collectors.toList()));

        List<BuildingPo> buildings = buildingMapper.searchBuildingByEstateId(buildingCriteria);
        if (CollectionUtils.isEmpty(buildings)) {
            return false;
        }

        //过滤非法数据，整理需要导入的栋座DataTable和房间DataTable
        for (ImportEstatePo po : estatePos) {
            List<EstatePo> estate = estates.stream()
                    .filter((x) -> x.getEstateCode().equals(po.getEstateCode()) && x.getEstateName().equals(po.getEstateName()))
                    .collect(Collectors.toList());

            if (CollectionUtils.isEmpty(estate)) {
                return false;
            }
            List<BuildingPo> building = buildings.stream()
                    .filter((x) -> x.getEstateID().equals(estate.get(0).getEstateID()) && x.getBuildingName().equals(po.getBuildingName()))
                    .collect(Collectors.toList());
            if (CollectionUtils.isEmpty(building)) {
                return false;
            }
            if (!building.get(0).getTotalFloors().equals(po.getFloorAll())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 导入楼盘数据
     */
    public void importEstate(List<ImportEstatePo> estatePos, Integer cityId, List<String> logDetail) {
        return;
//        if (CollectionUtils.isEmpty(estatePos)) {
//            Throwable throwable = new Throwable("导入楼盘清洗数据，参数错误");
//            throw new RuntimeException(ResultCode.Fail.getCode().toString(), throwable);
//        }
//        List<String> estateCodes = new ArrayList<>();
//        for (ImportEstatePo po : estatePos) {
//            if (!estateCodes.contains(po.getEstateCode())) {
//                estateCodes.add(po.getEstateCode());
//            }
//        }
//        //根据estatecode 集合查询楼盘
//        EstateCriteria estateCriteria = new EstateCriteria();
//        estateCriteria.setEstateCodes(estateCodes);
//        estateCriteria.setCityId(cityId);
//        List<EstatePo> estates = estateMapper.searchEstateByCode(estateCriteria);
//        if (CollectionUtils.isEmpty(estates)) {
//            return ;
//        }
//
//        //根据楼盘id 查询栋座信息
//        BuildingCriteria buildingCriteria = new BuildingCriteria();
//        buildingCriteria.setIncludedEstateId(estates.stream().map(x -> x.getEstateID()).collect(Collectors.toList()));
//
//        List<BuildingPo> buildings = buildingMapper.searchBuildingByEstateId(buildingCriteria);
//        if (CollectionUtils.isEmpty(buildings)) {
//            return;
//        }
//
//
//        //根据楼盘keyid 查询导入楼盘信息
//        HouseCriteria houseCriteria = new HouseCriteria();
//        houseCriteria.setIncludedEstateId(buildingCriteria.getIncludedEstateId());
//        List<HousePo> houses = houseMapper.searchHouseByEstateId(houseCriteria);
//        if (CollectionUtils.isEmpty(houses)) {
//            return;
//        }
//        //获取栋座类型对象（住宅）
//        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
//        enumItemCriteria.setEnumName( "BuildingType");
//        List<EnumItemPo> listEnumItem = enumItemMapper.searchByCriteria(enumItemCriteria);
//        List<EnumItemPo> enumItems = listEnumItem.stream()
//                .filter((x) -> x.getItemName().equals("住宅"))
//                .collect(Collectors.toList());
//        if (CollectionUtils.isEmpty(enumItems)) {
//            return;
//        }
//        EnumItemPo  enumItem=enumItems.get(0);
//
//
//
//        //获取栋座、房间表架构
//        DataTable buildingsToImport = this.GetTableSchema("EST_Building");
//        DataTable housesToImport = this.GetTableSchema("EST_House");
//
//        DataTable ormBuilding = this.GetTableSchema("ORM_BuildingID");
//        DataTable ormHouse = this.GetTableSchema("ORM_HouseID");
//
//        List<long> houseIdList = houseDao.GetSpBatchHouseId("House", table.Rows.Count - 1);
//
//        //成功导入的楼盘数据
//        Dictionary<string, int> estatesDic = new Dictionary<string, int>();
//        Dictionary<long, int> buildingFloor = new Dictionary<long, int>();
//        //过滤非法数据，整理需要导入的栋座DataTable和房间DataTable
//        for (int i = 1; i < table.Rows.Count; i++)
//        {
//            DataRow row = table.Rows[i];
//            string estateCode = row[0].ToString().Trim();
//            string estateName = row[1].ToString().Trim();
//            string buildingName = row[2].ToString().Trim();
//            string houseNo = row[3].ToString().Trim();
//            int floor = Convert.ToInt32(row[4].ToString().Trim());
//            int floorAll = Convert.ToInt32(row[5].ToString().Trim());
//            bool isNewHouse = !(string.IsNullOrWhiteSpace(row[6].ToString().Trim()) || row[6].ToString().Trim().Equals("否"));
//            decimal square = Convert.ToDecimal(row[7].ToString().Trim());
//            decimal insideSquare = Convert.ToDecimal(row[8].ToString().Trim());
//
//            Estate estate = estates.Find(a => a.EstateCode.Equals(estateCode) && a.EstateName.Equals(estateName));
//            long buildingId = 0;
//            bool houseNotFound = false;
//            Building building = buildings.Find(a => a.BuildingName.Equals(buildingName) && a.EstateID == estate.EstateID);
//                #region 栋座不存在
//            if (building == null)
//            {
//                DataRow buildingRow = null;
//                DataRow ormBuildingRow = null;
//                buildingRow = buildingsToImport.AsEnumerable().FirstOrDefault(a => a["BuildingName"].Equals(buildingName) && a["EstateID"].ToString().Equals(estate.EstateID.ToString()));
//                if (buildingRow == null)
//                {
//                    buildingId = buildingDao.GetPrimaryId("Building");
//                    buildingRow = buildingsToImport.NewRow();
//                    buildingRow["BuildingID"] = buildingId;
//                    buildingRow["EstateID"] = estate.EstateID;
//                    buildingRow["BuildingName"] = buildingName;
//                    buildingRow["CertName"] = "";
//                    buildingRow["PropertyUsage"] = 0;//物业类型
//                    buildingRow["BuildingType"] = enumItem.ItemID;//栋座类型
//                    buildingRow["FloorHeightType"] = 0; //建筑层高类型
//                    buildingRow["ArchitectureType"] = 0;//建筑类型
//                    buildingRow["UnitNumber"] = 0;//单元数
//                    buildingRow["RoomNumber"] = 0;//房间数
//                    buildingRow["ElevatorNumber"] = 0;//电梯数
//                    buildingRow["ElevatorRoomNumber"] = 0;//电梯对应的户数
//                    buildingRow["TotalFloors"] = floorAll;//总层数
//                    buildingRow["PropertyManagementFee"] = 0;//物业管理费
//                    buildingRow["Longitudes"] = 0;
//                    buildingRow["Latitudes"] = 0;
//                    buildingRow["CompleteYear"] = DBNull.Value;
//                    buildingRow["OwnHouseType"] = DBNull.Value;
//                    buildingRow["StairType"] = 0;
//                    buildingRow["StartFloor"] = DBNull.Value;
//                    buildingRow["ArchitecturalStructure"] = 0;
//                    buildingRow["BasementFloor"] = 0;
//                    buildingRow["DataSource"] = 1;
//                    buildingRow["DenyAdd"] = false;
//                    buildingRow["DenyUpdate"] = false;
//                    buildingRow["DenyDelete"] = false;
//                    buildingRow["IsInheritUpdate"] = false;
//                    buildingRow["IsRecycleBin"] = false;
//                    buildingRow["IsDelete"] = false;
//                    buildingRow["CreateUserNo"] = userno;
//                    buildingRow["CreateUserName"] = username;
//                    buildingRow["UpdateUserNo"] = userno;
//                    buildingRow["UpdateUserName"] = username;
//                    buildingRow["CreateTime"] = DateTime.Now;
//                    buildingRow["UpdateTime"] = DateTime.Now;
//
//                    //orm_building
//                    ormBuildingRow = ormBuilding.NewRow();
//                    ormBuildingRow["BuildingID"] = buildingId;
//                    ormBuildingRow["BuildingCode"] = "B" + cityid.ToString().Substring(0, 4) + this.Convert10To36(buildingId).PadLeft(6, '0');
//                    ormBuildingRow["APlusID"] = Guid.NewGuid();
//                    ormBuildingRow["CreateTime"] = DateTime.Now;
//                    ormBuildingRow["UpdateTime"] = DateTime.Now;
//
//                    buildingsToImport.Rows.Add(buildingRow);
//                    ormBuilding.Rows.Add(ormBuildingRow);
//
//
//
//                }
//                else
//                {
//                    buildingId = Convert.ToInt64(buildingRow["BuildingID"]);
//                }
//                if (!housesToImport.AsEnumerable().Any(a => a["RoomNo"].Equals(houseNo) && a["BuildingID"].ToString().Equals(buildingRow["BuildingID"].ToString())))
//                {
//                    houseNotFound = true;
//                }
//            }
//                #endregion
//                #region 栋座已存在
//                else
//            {
//                buildingId = building.BuildingID;
//                //修改栋座不一致
//                if (building.TotalFloors != floorAll && !buildingFloor.ContainsKey(building.BuildingID))
//                {
//                    buildingFloor.Add(building.BuildingID, floorAll);
//                }
//                if (!houses.Exists(a => a.RoomNo.Equals(houseNo) && a.BuildingID == building.BuildingID)
//                        && !housesToImport.AsEnumerable().Any(a => a["RoomNo"].Equals(houseNo) && a["BuildingID"].ToString().Equals(building.BuildingID.ToString())))
//                {
//                    houseNotFound = true;
//                }
//            }
//                #endregion
//
//            if (houseNotFound)
//            {
//                long houseid = houseIdList[i - 1];
//                var houseRow = housesToImport.NewRow();
//                houseRow["HouseID"] = houseid;
//                houseRow["EstateID"] = estate.EstateID;
//                houseRow["BuildingID"] = buildingId;
//                houseRow["RoomNo"] = houseNo;
//                houseRow["HouseRightName"] = houseNo;
//                houseRow["UnitName"] = buildingName;
//                houseRow["IsNewHouse"] = isNewHouse;
//                houseRow["IsDuplexHouse"] = 0;
//                houseRow["PropertyUsage"] = 0;
//                houseRow["HouseTypeImgID"] = 0;
//                houseRow["ShareArea"] = 0;
//                houseRow["BuildingArea"] = square;//建筑面积
//                houseRow["ActualArea"] = insideSquare;  //实用面积
//                houseRow["HouseType"] = 0;
//                houseRow["Floor"] = floor;
//                houseRow["TotalFloor"] = floorAll;
//                houseRow["FloorName"] = DBNull.Value;
//                houseRow["Direction"] = DBNull.Value;
//                houseRow["RoomNumber"] = 0;
//                houseRow["HallNumber"] = 0;
//                houseRow["ToiletNumber"] = 0;
//                houseRow["BalconyNumber"] = 0;
//                houseRow["KitchenNumber"] = 0;
//                houseRow["Terrace"] = DBNull.Value;
//                houseRow["Garden"] = DBNull.Value;
//                houseRow["Parking"] = 0;
//                houseRow["ParkingLocation"] = DBNull.Value;
//                houseRow["DataSource"] = 1;
//                houseRow["IsLock"] = false;
//                houseRow["IsRecycleBin"] = false;
//                houseRow["IsDelete"] = false;
//                houseRow["IsHouseTypeImgLinked"] = false;
//                houseRow["CreateUserNo"] = userno;
//                houseRow["CreateUserName"] = username;
//                houseRow["UpdateUserNo"] = userno;
//                houseRow["UpdateUserName"] = username;
//                houseRow["CreateTime"] = DateTime.Now;
//                houseRow["UpdateTime"] = DateTime.Now;
//                housesToImport.Rows.Add(houseRow);
//
//                var ormHouseRow = ormHouse.NewRow();
//                ormHouseRow["HouseID"] = houseid;
//                ormHouseRow["HouseCode"] = "H" + cityid.ToString().Substring(0, 4) + this.Convert10To36(houseid).PadLeft(6, '0');
//                ormHouseRow["APlusID"] = Guid.NewGuid();
//                ormHouseRow["CreateTime"] = DateTime.Now;
//                ormHouseRow["UpdateTime"] = DateTime.Now;
//                ormHouse.Rows.Add(ormHouseRow);
//
//                //将导入房间记录字典
//                if (estatesDic.ContainsKey(estate.EstateCode + estate.EstateName))
//                {
//                    estatesDic[estate.EstateCode + estate.EstateName] += 1;
//                }
//                else
//                {
//                    estatesDic.Add(estate.EstateCode + estate.EstateName, 1);
//                }
//            }
//        }
//
//
//        //批量执行进入数据库
//        this.BulkInsertAll(buildingsToImport, "EST_Building");
//        this.BulkInsertAll(housesToImport, "EST_House");
//
//        this.BulkInsertAll(ormBuilding, "ORM_BuildingID");
//        this.BulkInsertAll(ormHouse, "ORM_HouseID");
//
//        List<int> estatesids = estates.Select(i => i.EstateID).ToList();
//
//        this.CalcBuildingNumber(estatesids);
//
//        List<BatchBulidingFloor> batchListBuliding = new List<BatchBulidingFloor>();
//        foreach (var item in buildingFloor)
//        {
//            BatchBulidingFloor f = new BatchBulidingFloor
//            {
//                BuildingID = item.Key,
//                        TotalFloors = item.Value
//            };
//            batchListBuliding.Add(f);
//        }
//        if (batchListBuliding?.Count > 0)
//        {
//            this.BatachEditBuildingFloor(batchListBuliding);//更新不一致楼层
//        }
//
//        //记录导入日志
//        List<string> logList = new List<string>();
//        foreach (var item in estatesDic)
//        {
//            logList.Add(string.Format("成功导入{0}{1}个房间。", item.Key, item.Value));
//        }
//        logDetail = logList;

    }


    /**
     * 0进制转36进制
     */
    private String Convert10To36(Long intNum10) {
        HashMap<String, String> hashtable = new HashMap<String, String>();
        hashtable.put("0", "0");
        hashtable.put("1", "1");
        hashtable.put("2", "2");
        hashtable.put("3", "3");
        hashtable.put("4", "4");
        hashtable.put("5", "5");
        hashtable.put("6", "6");
        hashtable.put("7", "7");
        hashtable.put("8", "8");
        hashtable.put("9", "9");
        hashtable.put("10", "A");
        hashtable.put("11", "B");
        hashtable.put("12", "C");
        hashtable.put("13", "D");
        hashtable.put("14", "E");
        hashtable.put("15", "F");
        hashtable.put("16", "G");
        hashtable.put("17", "H");
        hashtable.put("18", "I");
        hashtable.put("19", "J");
        hashtable.put("20", "K");
        hashtable.put("21", "L");
        hashtable.put("22", "M");
        hashtable.put("23", "N");
        hashtable.put("24", "O");
        hashtable.put("25", "P");
        hashtable.put("26", "Q");
        hashtable.put("27", "R");
        hashtable.put("28", "S");
        hashtable.put("29", "T");
        hashtable.put("30", "U");
        hashtable.put("31", "V");
        hashtable.put("32", "W");
        hashtable.put("33", "X");
        hashtable.put("34", "Y");
        hashtable.put("35", "Z");
        String strNum36 = "";
        Long result = intNum10 / 36;
        Long remain = intNum10 % 36;
        if (hashtable.containsKey(remain.toString())) {
            strNum36 = hashtable.get(remain.toString()) + "" + strNum36.toString();
        }
        intNum10 = result;
        while (intNum10 / 36 != 0) {
            result = intNum10 / 36;
            remain = intNum10 % 36;
            if (hashtable.containsKey(remain.toString())) {
                strNum36 = hashtable.get(remain.toString()) + "" + strNum36.toString();
            }
            intNum10 = result;
        }
        if (intNum10 > 0 && intNum10 < 36 && hashtable.containsKey(intNum10.toString())) {
            strNum36 = hashtable.get(intNum10.toString()) + "" + strNum36.toString();
        }
        return strNum36.toUpperCase(Locale.ROOT);
    }

    /**
     * setEstatePublicState
     */
    public Integer setEstatePublicState(List<Integer> estateIds, Boolean isPublic) {
        return estateMapper.setEstatePublicState(estateIds, isPublic, authUserUtils.getCurrentUserInfo().getUserName(), authUserUtils.getCurrentUserInfo().getUserNo());
    }

    public List<Integer> setMarketLevelToThreeByEstateId(List<Integer> ids) {
        return estateMapper.setMarketLevelToThreeByEstateId(ids);
    }

    public List<Integer> getInUseHouseTypeImgByEstateId(Integer estateId) {
        return estateMapper.getInUseHouseTypeImgByEstateId(estateId);
    }
}