package com.hdc.entity.po.criteria;

import lombok.Data;

import java.util.List;

/**
*栋座搜索条件
**/
@Data
public class BuildingCriteria extends BaseCriteria {


    /**
     * 栋座名称
     **/
    public String buildingName;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 楼盘id集合
     **/
    public List<Integer> includedEstateId;

    /**
     * 栋座id集合
     **/
    public List<Long> includedBuildingId;

    public String orderBySQL=orderBySQL();
    @Override
    public String orderBySQL() {
        return "[BuildingName] ASC";
    }
}
