package com.hdc.entity.po.building;

import lombok.Data;

/**
 *栋座继承修改
 **/
@Data
public class IsInheritUpdateBuildingPo {

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 总楼层
     **/
    public Integer totalFloors;

    /**
     * 起始楼层
     **/
    public Integer startFloor;

    /**
     * 梯数
     **/
    public Integer elevatorNumber;

    /**
     * 户数
     **/
    public Integer elevatorRoomNumber;

    /**
     * 楼梯类型
     **/
    public Integer stairType;
}
