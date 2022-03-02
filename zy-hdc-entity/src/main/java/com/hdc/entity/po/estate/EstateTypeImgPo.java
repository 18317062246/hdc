package com.hdc.entity.po.estate;

import lombok.Data;

import java.math.BigDecimal;

/**
*户型图实体
**/
@Data
public class EstateTypeImgPo {
    /**
     * 户型图id
     **/
    public Integer houseTypeImgID;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 户型图名称
     **/
    public String houseTypeName;

    /**
     * 室数
     **/
    public Integer roomNumber;

    /**
     * 厅数
     **/
    public Integer hallNumber;

    /**
     * 卫数
     **/
    public Integer toiletNumber;

    /**
     * 阳台数
     **/
    public Integer balconyNumber;

    /**
     * 厨房数
     **/
    public Integer kitchenNumber;

    /**
     * 花园数
     **/
    public Integer gardenNumber;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 分摊面积
     **/
    public BigDecimal shareArea;

    /**
     * 图片地址
     **/
    public String imgPath;

    /**
     * 户型说明
     **/
    public String houseTypeDESC;

    /**
     * 是否主力户型
     **/
    public Boolean isMain;

    /**
     * 创建时间(时间戳)
     **/
    public Long createTime;

    /**
     * 更新时间(时间戳)
     **/
    public Long updateTime;

    /**
     * 用户编号
     **/
    public String userNo;

    /**
     * 用户名称
     **/
    public String userName;
}
