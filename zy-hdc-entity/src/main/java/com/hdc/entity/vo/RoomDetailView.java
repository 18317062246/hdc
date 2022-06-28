package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class RoomDetailView implements Serializable {


    /**
     * 起始楼层
     **/
    public Integer floorFrom;

    /**
     * 终止楼层
     **/
    public Integer floorTo;

    /**
     * 房号起始
     **/
    public String roomNoFrom;

    /**
     * 房号终止
     **/
    public String roomNoTo;



    private String roomSingle;

    /**
     * 房源id
     **/
    public Long houseId;
    private Long roomCode;

    private Long buildingID;

    private String roomNo;

    /**
     * 所在楼层
     **/
    public Integer floor;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 房号产证名
     **/
    public String houseRightName;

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
     * 是否锁定
     **/
    public String isLock;

    /**
     * 是否一手
     **/
    public String isNewHouse;


    /**
     * 是否特殊房号
     **/
    public String isSpecialRoomNo;


    /**
     * 是否双拼
     **/
    public String isDuplexHouse;

    /**
     * 朝向
     **/
    public Integer direction;

    /**
     * 前缀
     **/
    public String namePrefix;
}
