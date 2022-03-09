package com.hdc.entity.po.estate;

import lombok.Data;

import java.math.BigDecimal;

/**
 *导入楼盘清洗数据
 **/
@Data
public class ImportEstatePo {
    /**
     *estateCode
     **/
    public String estateCode;
    /**
     *estateName
     **/
    public String estateName;
    /**
     *buildingName
     **/
    public String buildingName;
    /**
     *houseNo
     **/
    public String houseNo;
    /**
     *floor
     **/
    public Integer floor;
    /**
     *floorAll
     **/
    public Integer floorAll;
    /**
     *square
     **/
    public BigDecimal square;
    /**
     *insideSquare
     **/
    public BigDecimal insideSquare;
}
