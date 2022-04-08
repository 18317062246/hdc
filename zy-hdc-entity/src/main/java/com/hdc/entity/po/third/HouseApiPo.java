package com.hdc.entity.po.third;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hdc.entity.constants.JwtConstants;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * A+ 调用 兼容旧版本 不要修改大小写规范
 * */
public class HouseApiPo{

    /**
     * 房源id
     **/
    public Long houseID;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * A+对应housekeyid Guid类型
     **/
    public String aplusID;
    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 栋座类型
     **/
    public Integer buildingType;

    /**
     * 栋座类型名称
     **/
    public String buildingTypeName;

    /**
     * 房号规则 正则表达式
     **/
    public String houseRoomNoRule;

    /**
     * 是否特殊房号
     **/
    public Boolean isSpecialRoomNo;

    /**
     * 房号产证名
     **/
    public String houseRightName;

    /**
     * 房间号
     **/
    public String roomNo;

    /**
     * 单元名称
     **/
    public String unitName;

    /**
     * 特殊房号
     **/
    public String specialRoomNo;


    /**
     * 是否一手
     **/
    public Boolean isNewHouse;

    /**
     * 是否双拼
     **/
    public Boolean isDuplexHouse;

    /**
     * 房屋用途
     **/
    public Integer propertyUsage;

    /**
     * 户型图id
     **/
    public Integer houseTypeImgID;

    /**
     * 分摊面积
     **/
    public BigDecimal shareArea;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 户型结构
     **/
    public Integer houseType;

    /**
     * 所在楼层
     **/
    public Integer floor;

    /**
     * 总楼层
     **/
    public Integer totalFloor;

    /**
     * 名义层
     **/
    public String floorName;

    /**
     * 朝向
     **/
    public Integer direction;

    /**
     * 室
     **/
    public Integer roomNumber;

    /**
     * 厅
     **/
    public Integer hallNumber;

    /**
     * 卫
     **/
    public Integer toiletNumber;

    /**
     * 阳台
     **/
    public Integer balconyNumber;

    /**
     * 厨房
     **/
    public Integer kitchenNumber;

    /**
     * 露台
     **/
    public String terrace;

    /**
     * 花园
     **/
    public String garden;

    /**
     * 花园数
     **/
    public Integer gardenNumber;

    /**
     * 车位
     **/
    public Integer parking;

    /**
     * 车位位置
     **/
    public String parkingLocation;

    /**
     * 数据来源
     **/
    public String dataSource;

    /**
     * 是否锁定
     **/
    public Boolean isLock;

    /**
     * 是否回收站
     **/
    public Boolean isRecycleBin;

    /**
     * 是否标记删除
     **/
    public Boolean isDelete;

    /**
     * 是否关联户型图
     **/
    public Boolean isHouseTypeImgLinked;

    /**
     * 创建用户
     **/
    public String createUserNo;

    /**
     * 创建用户名称
     **/
    public String createUserName;

    /**
     * 创建时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新用户
     **/
    public String updateUserNo;

    /**
     * 更新用户名称
     **/
    public String updateUserName;

    /**
     * 更新时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;

    /**
     * 是否允许修改房号
     **/
    public Boolean isNotUpdateRoomNo;

    /**
     * 起始楼层
     **/
    public Integer startFloor;

    /**
     * 是否公租房
     **/
    public Boolean isPublicHouse;
    /**
     * 得房率
     **/
    public BigDecimal areaNetRate;
    /**
     * 层高
     **/
    public BigDecimal floorHeight;
    /**
     * 楼层ID
     **/
    public Integer floorID;
@JsonProperty("HouseID")
    public Long getHouseID() {
        return houseID;
    }

    public void setHouseID(Long houseID) {
        this.houseID = houseID;
    }

    @JsonProperty("EstateID")
    public Integer getEstateID() {
        return estateID;
    }

    public void setEstateID(Integer estateID) {
        this.estateID = estateID;
    }

    @JsonProperty("AplusID")
    public String getAplusID() {
        return aplusID;
    }

    public void setAplusID(String aplusID) {
        this.aplusID = aplusID;
    }

    @JsonProperty("BuildingID")
    public Long getBuildingID() {
        return buildingID;
    }

    public void setBuildingID(Long buildingID) {
        this.buildingID = buildingID;
    }

    @JsonProperty("BuildingType")
    public Integer getBuildingType() {
        return buildingType;
    }

    public void setBuildingType(Integer buildingType) {
        this.buildingType = buildingType;
    }

    @JsonProperty("BuildingTypeName")
    public String getBuildingTypeName() {
        return buildingTypeName;
    }

    public void setBuildingTypeName(String buildingTypeName) {
        this.buildingTypeName = buildingTypeName;
    }

    @JsonProperty("HouseRoomNoRule")
    public String getHouseRoomNoRule() {
        return houseRoomNoRule;
    }

    public void setHouseRoomNoRule(String houseRoomNoRule) {
        this.houseRoomNoRule = houseRoomNoRule;
    }

    @JsonProperty("IsSpecialRoomNo")
    public Boolean getSpecialRoomNo() {
        return isSpecialRoomNo;
    }

    public void setSpecialRoomNo(String specialRoomNo) {
        this.specialRoomNo = specialRoomNo;
    }

    @JsonProperty("IsNewHouse")
    public Boolean getNewHouse() {
        return isNewHouse;
    }

    public void setNewHouse(Boolean isNewHouse) {
        isNewHouse = isNewHouse;
    }

    @JsonProperty("IsDuplexHouse")
    public Boolean getDuplexHouse() {
        return isDuplexHouse;
    }

    public void setDuplexHouse(Boolean isDuplexHouse) {
        isDuplexHouse = isDuplexHouse;
    }

    @JsonProperty("PropertyUsage")
    public Integer getPropertyUsage() {
        return propertyUsage;
    }

    public void setPropertyUsage(Integer propertyUsage) {
        this.propertyUsage = propertyUsage;
    }

    @JsonProperty("HouseTypeImgID")
    public Integer getHouseTypeImgID() {
        return houseTypeImgID;
    }

    public void setHouseTypeImgID(Integer houseTypeImgID) {
        this.houseTypeImgID = houseTypeImgID;
    }

    @JsonProperty("ShareArea")
    public BigDecimal getShareArea() {
        return shareArea;
    }

    public void setShareArea(BigDecimal shareArea) {
        this.shareArea = shareArea;
    }

    @JsonProperty("BuildingArea")
    public BigDecimal getBuildingArea() {
        return buildingArea;
    }

    public void setBuildingArea(BigDecimal buildingArea) {
        this.buildingArea = buildingArea;
    }

    @JsonProperty("ActualArea")
    public BigDecimal getActualArea() {
        return actualArea;
    }

    public void setActualArea(BigDecimal actualArea) {
        this.actualArea = actualArea;
    }

    @JsonProperty("HouseType")
    public Integer getHouseType() {
        return houseType;
    }

    public void setHouseType(Integer houseType) {
        this.houseType = houseType;
    }

    @JsonProperty("Floor")
    public Integer getFloor() {
        return floor;
    }

    public void setFloor(Integer floor) {
        this.floor = floor;
    }

    @JsonProperty("TotalFloor")
    public Integer getTotalFloor() {
        return totalFloor;
    }

    public void setTotalFloor(Integer totalFloor) {
        this.totalFloor = totalFloor;
    }

    @JsonProperty("FloorName")
    public String getFloorName() {
        return floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

    @JsonProperty("Direction")
    public Integer getDirection() {
        return direction;
    }

    public void setDirection(Integer direction) {
        this.direction = direction;
    }

    @JsonProperty("RoomNumber")
    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    @JsonProperty("HallNumber")
    public Integer getHallNumber() {
        return hallNumber;
    }

    public void setHallNumber(Integer hallNumber) {
        this.hallNumber = hallNumber;
    }

    @JsonProperty("ToiletNumber")
    public Integer getToiletNumber() {
        return toiletNumber;
    }

    public void setToiletNumber(Integer toiletNumber) {
        this.toiletNumber = toiletNumber;
    }

    @JsonProperty("BalconyNumber")
    public Integer getBalconyNumber() {
        return balconyNumber;
    }

    public void setBalconyNumber(Integer balconyNumber) {
        this.balconyNumber = balconyNumber;
    }

    @JsonProperty("KitchenNumber")
    public Integer getKitchenNumber() {
        return kitchenNumber;
    }

    public void setKitchenNumber(Integer kitchenNumber) {
        this.kitchenNumber = kitchenNumber;
    }

    @JsonProperty("Terrace")
    public String getTerrace() {
        return terrace;
    }

    public void setTerrace(String terrace) {
        this.terrace = terrace;
    }

    @JsonProperty("Garden")
    public String getGarden() {
        return garden;
    }

    public void setGarden(String garden) {
        this.garden = garden;
    }

    @JsonProperty("GardenNumber")
    public Integer getGardenNumber() {
        return gardenNumber;
    }

    public void setGardenNumber(Integer gardenNumber) {
        this.gardenNumber = gardenNumber;
    }

    @JsonProperty("Parking")
    public Integer getParking() {
        return parking;
    }

    public void setParking(Integer parking) {
        this.parking = parking;
    }

    @JsonProperty("ParkingLocation")
    public String getParkingLocation() {
        return parkingLocation;
    }

    public void setParkingLocation(String parkingLocation) {
        this.parkingLocation = parkingLocation;
    }

    @JsonProperty("DataSource")
    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    @JsonProperty("IsLock")
    public Boolean getLock() {
        return isLock;
    }

    @JsonProperty("IsLock")
    public void setLock(Boolean isLock) {
        isLock = isLock;
    }

    @JsonProperty("IsRecycleBin")
    public Boolean getRecycleBin() {
        return isRecycleBin;
    }

    public void setRecycleBin(Boolean isRecycleBin) {
        isRecycleBin = isRecycleBin;
    }

    @JsonProperty("IsDelete")
    public Boolean getDelete() {
        return isDelete;
    }

    public void setDelete(Boolean isDelete) {
        isDelete = isDelete;
    }

    @JsonProperty("IsHouseTypeImgLinked")
    public Boolean getHouseTypeImgLinked() {
        return isHouseTypeImgLinked;
    }

    public void setHouseTypeImgLinked(Boolean isHouseTypeImgLinked) {
        isHouseTypeImgLinked = isHouseTypeImgLinked;
    }

    @JsonProperty("CreateUserNo")
    public String getCreateUserNo() {
        return createUserNo;
    }

    public void setCreateUserNo(String createUserNo) {
        this.createUserNo = createUserNo;
    }

    @JsonProperty("CreateUserName")
    public String getCreateUserName() {
        return createUserName;
    }

    public void setCreateUserName(String createUserName) {
        this.createUserName = createUserName;
    }

    @JsonProperty("CreateTime")
    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @JsonProperty("UpdateUserNo")
    public String getUpdateUserNo() {
        return updateUserNo;
    }

    public void setUpdateUserNo(String updateUserNo) {
        this.updateUserNo = updateUserNo;
    }

    @JsonProperty("UpdateUserName")
    public String getUpdateUserName() {
        return updateUserName;
    }

    public void setUpdateUserName(String updateUserName) {
        this.updateUserName = updateUserName;
    }

    @JsonProperty("UpdateTime")
    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    @JsonProperty("IsNotUpdateRoomNo")
    public Boolean getNotUpdateRoomNo() {
        return isNotUpdateRoomNo;
    }

    public void setNotUpdateRoomNo(Boolean isNotUpdateRoomNo) {
        isNotUpdateRoomNo = isNotUpdateRoomNo;
    }

    @JsonProperty("StartFloor")
    public Integer getStartFloor() {
        return startFloor;
    }

    public void setStartFloor(Integer startFloor) {
        this.startFloor = startFloor;
    }

    @JsonProperty("IsPublicHouse")
    public Boolean getPublicHouse() {
        return isPublicHouse;
    }

    public void setPublicHouse(Boolean isPublicHouse) {
        isPublicHouse = isPublicHouse;
    }

    @JsonProperty("AreaNetRate")
    public BigDecimal getAreaNetRate() {
        return areaNetRate;
    }

    public void setAreaNetRate(BigDecimal areaNetRate) {
        this.areaNetRate = areaNetRate;
    }

    @JsonProperty("FloorHeight")
    public BigDecimal getFloorHeight() {
        return floorHeight;
    }

    public void setFloorHeight(BigDecimal floorHeight) {
        this.floorHeight = floorHeight;
    }

    @JsonProperty("FloorID")
    public Integer getFloorID() {
        return floorID;
    }

    public void setFloorID(Integer floorID) {
        this.floorID = floorID;
    }

    public void setSpecialRoomNo(Boolean isSpecialRoomNo) {
        isSpecialRoomNo = isSpecialRoomNo;
    }

    @JsonProperty("HouseRightName")
    public String getHouseRightName() {
        return houseRightName;
    }

    public void setHouseRightName(String houseRightName) {
        this.houseRightName = houseRightName;
    }

    @JsonProperty("RoomNo")
    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    @JsonProperty("UnitName")
    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }
}
