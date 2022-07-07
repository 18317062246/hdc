package com.hdc.apidubbo.dto.response;


import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
*第三方的房源接口实体
**/
@Data
public class HdcHouseByThirdResponse implements Serializable {
    /**
     * 房源id
     **/
    public Long houseID;
    /**
     * 房源code
     **/
    public String houseCode;
    /**
     * A+ ID
     **/
    public String aplusID;
    /**
     * 楼盘名
     **/
    public String estateName;
    /**
     * 行政区名
     **/
    public String districtName;
    /**
     * 片区名
     **/
    public String zoneName;
    /**
     * 栋座名
     **/
    public String buildingName;
    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;
    /**
     * 房间号
     **/
    public String roomNo;
    /**
     * 单元名
     **/
    public String unitName;
    /**
     * 所在楼层
     **/
    public Integer floor;
    /**
     * 总楼层
     **/
    public Integer totalFloor;
}