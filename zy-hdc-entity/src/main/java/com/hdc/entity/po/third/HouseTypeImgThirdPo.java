package com.hdc.entity.po.third;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * A+返回数据
 * */
@Data
public class HouseTypeImgThirdPo implements Serializable {
    /**
     * 户型图id
     **/
    @JSONField(name = "HouseTypeImgID")
    public Integer houseTypeImgID;

    /**
     * 楼盘id
     **/
    @JSONField(name = "EstateID")
    public Integer estateID;

    /**
     * 户型图名称
     **/
    @JSONField(name = "HouseTypeName")
    public String houseTypeName;

    /**
     * 室数
     **/
    @JSONField(name = "RoomNumber")
    public Integer roomNumber;

    /**
     * 厅数
     **/
    @JSONField(name = "HallNumber")
    public Integer hallNumber;

    /**
     * 卫数
     **/
    @JSONField(name = "ToiletNumber")
    public Integer toiletNumber;

    /**
     * 阳台数
     **/
    @JSONField(name = "BalconyNumber")
    public Integer balconyNumber;

    /**
     * 厨房数
     **/
    @JSONField(name = "KitchenNumber")
    public Integer kitchenNumber;

    /**
     * 花园数
     **/
    @JSONField(name = "GardenNumber")
    public Integer gardenNumber;

    /**
     * 建筑面积
     **/
    @JSONField(name = "BuildingArea")
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    @JSONField(name = "ActualArea")
    public BigDecimal actualArea;

    /**
     * 分摊面积
     **/
    @JSONField(name = "ShareArea")
    public BigDecimal shareArea;

    /**
     * 图片地址
     **/
    @JSONField(name = "ImgPath")
    public String imgPath;

    /**
     * 户型说明
     **/
    @JSONField(name = "HouseTypeDESC")
    public String houseTypeDESC;

    /**
     * 是否主力户型
     **/
    @JSONField(name = "IsMain")
    public Boolean isMain;


    /**
     * 是否标记删除
     **/
    @JSONField(name = "IsDelete")
    public Boolean isDelete;

    /**
     * 创建时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JSONField(name = "CreateTime")
    public Date createTime;

    /**
     * 更新时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JSONField(name = "UpdateTime")
    public Date updateTime;

    /**
     * 用户编号
     **/
    @JSONField(name = "UserNo")
    public String userNo;

    /**
     * 用户名称
     **/
    @JSONField(name = "UserName")
    public String userName;
}
