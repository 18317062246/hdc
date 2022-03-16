package com.hdc.entity.po.house;

import lombok.Data;

import java.math.BigDecimal;

/**
 *第三方的房源接口实体
 **/
@Data
public class HouseByThirdPo {

    /**
     * 房源id
     **/
    public Long houseIDresultType;
    /**
     * 房源code
     **/
    public String houseCoderesultType;
    /**
     * A+ ID
     **/
    public String aplusIDresultType;
    /**
     * 楼盘名
     **/
    public String estateNameresultType;
    /**
     * 行政区名
     **/
    public String districtNameresultType;
    /**
     * 片区名
     **/
    public String zoneNameresultType;
    /**
     * 栋座名
     **/
    public String buildingNameresultType;
    /**
     * 建筑面积
     **/
    public BigDecimal buildingArearesultType;
    /**
     * 房间号
     **/
    public String roomNoresultType;
    /**
     * 单元名
     **/
    public String unitNameresultType;
    /**
     * 所在楼层
     **/
    public Integer floorresultType;
    /**
     * 总楼层
     **/
    public Integer totalFloorresultType;
}