package com.hdc.entity.po.estate;

import lombok.Data;

/**
 *门店对应楼盘实体
 **/
@Data
public class EstateStorePo {

    /**
     * 门店id
     **/
    public int storeID;

    /**
     * 楼盘id
     **/
    public int estateID;

    /**
     * 楼盘名
     **/
    public String estateName;

}
