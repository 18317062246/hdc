package com.hdc.entity.po.criteria;

import lombok.Data;

import java.util.List;

/**
 * 批量转移房间 条件
 * */
@Data
public class BatchTransferHouseCriteria {

    /**
     * 房源id集合
     */
    public List<Long> houseIds;

    /**
     * 源栋座id
     */
    public Long originBuildingId;

    /**
     * 目标栋座id
     */
    public Long targetBuildingId;

    /**
     * 目标楼盘id
     */
    public Integer targetEstateId;

    /**
     * 源楼盘id
     */
    public Integer originEstateId;
    /**
     * 房间数
     */
    public Integer roomNumber;
}