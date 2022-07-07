package com.hdc.apidubbo.dto.request;


import com.hdc.apidubbo.dto.HdcBaseApiSearch;
import lombok.Data;

import java.io.Serializable;

/**
*根据条件搜索房源
**/
@Data
public class HdcGetHousesByCriteriaRequest extends HdcBaseApiSearch implements Serializable {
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