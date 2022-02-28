package com.hdc.entity.po.criteria;

import lombok.Data;

/**
*楼盘和栋座端口值相同的栋座搜索
**/
@Data
public class BuildingByEstatePeerCompanyCriteria {
    /**
     * 楼盘id
     **/
    public Integer estateId;
    /**
     * 端口项id
     **/
    public Integer enumItemId;
}