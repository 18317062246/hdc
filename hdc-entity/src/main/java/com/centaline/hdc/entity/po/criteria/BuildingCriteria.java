package com.centaline.hdc.entity.po.criteria;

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
     * 物业用途
     **/
    public List<Integer> propertyUsages;

    public String orderBySQL=orderBySQL();
    /**
     * 楼盘名称
     */
    private String estateName;
    @Override
    public String orderBySQL() {
        return " LEFT (BuildingName, PATINDEX ( '%[0-9]%' ,BuildingName) - 1 ), STUFF (BuildingName, 1 , PATINDEX ( '%[0-9]%' ,BuildingName) - 1 , '' ) * 1  asc ,[BuildingName] ASC";
    }
}
