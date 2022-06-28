package com.hdc.entity.dto.request.building;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*栋座搜索请求
**/
@Data
public class SearchBuildingRequest extends BaseSearch implements Serializable {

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
     * 楼盘业务类型1：住宅，2：写字楼，3：商铺
     **/
    public Integer estateBusinessType;
    /**
     * 物业用途
     **/
    public List<Integer> propertyUsages;
}