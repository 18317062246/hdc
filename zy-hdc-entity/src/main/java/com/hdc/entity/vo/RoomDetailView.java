package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class RoomDetailView {

    private Boolean roomSingle;
    private Boolean roomBatch;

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
    public Boolean isLock;

    /**
     * 是否一手
     **/
    public Boolean isNewHouse;


    /**
     * 是否特殊房号
     **/
    public Boolean isSpecialRoomNo;


    /**
     * 是否双拼
     **/
    public Boolean isDuplexHouse;

}
