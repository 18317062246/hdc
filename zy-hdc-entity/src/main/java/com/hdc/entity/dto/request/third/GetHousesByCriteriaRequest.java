package com.hdc.entity.dto.request.third;

import com.alibaba.fastjson.annotation.JSONField;
import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

/**
*根据条件搜索房源
**/
@Data
public class GetHousesByCriteriaRequest extends BaseSearch {
    /**
     * 房源code
     **/
    @JSONField(name = "HouseCode")
    public String houseCode;
    /**
     * 楼盘名
     **/
    @JSONField(name = "EstateName")
    public String estateName;
    /**
     * 栋座名
     **/
    @JSONField(name = "BuildingName")
    public String buildingName;
    /**
     * 房间号
     **/
    @JSONField(name = "RoomNo")
    public String roomNo;
}