package com.hdc.entity.po.house;

import lombok.Data;

/**
*户型图关联
**/
@Data
public class HouseTypeImgPo {
    /**
     * 房间id
     **/
    public Long houseID;

    /**
     * 户型图id
     **/
    public Long houseTypeImgID;

    /**
     * 创建时间
     **/
    public Long createTime;

    /**
     * 更新时间
     **/
    public Long updateTime;
}