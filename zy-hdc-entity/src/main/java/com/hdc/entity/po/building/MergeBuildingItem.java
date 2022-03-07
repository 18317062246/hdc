package com.hdc.entity.po.building;

import lombok.Data;

/**
 *栋座合并
 **/
@Data
public class MergeBuildingItem {

    public Integer targetEstateID;

    public Long targetBuildingID;

    public Long originBuildingId;
}
