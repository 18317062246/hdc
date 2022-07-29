package com.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*栋座搜索条件
**/
@Data
public class BuildingCriteria extends BaseCriteria implements Serializable {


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

    /**
     *  楼盘商业类型(1:住宅,2:商业:3写字楼) 
     **/
    public Integer estateBusinessType;
    /**
     * 物业用途
     **/
    public List<Integer> propertyUsages;

    public String orderBySQL=orderBySQL();
    @Override
    public String orderBySQL() {
            return "[CreateTime] DESC";
    }
}
