package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class RoomInfoView {
    public RoomInfoView(String _roomCode){
        roomCode=_roomCode;
    }
    private String roomCode;

    /**
     * 所在楼层
     **/
    public Integer floor;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;


    /**
     * 房号产证名
     **/
    public String houseRightName;

    /**
     * 户型结构
     **/
    public String houseType;

    /**
     * 是否锁定
     **/
    public String isLock;
}
