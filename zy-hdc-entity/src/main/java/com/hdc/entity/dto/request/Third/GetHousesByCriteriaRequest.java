package com.hdc.entity.dto.request.Third;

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
    public String houseCode;
    /**
     * 楼盘名
     **/
    public String estateName;
    /**
     * 栋座名
     **/
    public String buildingName;
    /**
     * 房间号
     **/
    public String roomNo;
}