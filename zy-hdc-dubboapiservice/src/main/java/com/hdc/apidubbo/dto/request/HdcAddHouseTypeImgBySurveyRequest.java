package com.hdc.apidubbo.dto.request;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Dictionary;
import java.util.List;

/**
 * 添加户型实勘图片，关联户型图
 **/
@Data
public class HdcAddHouseTypeImgBySurveyRequest {
    private static final long serialVersionUID = 5573832826736049151L;
    /**
     * 房间 keyid
     **/
    public String houseKeyId;
    /**
     * 图片地址
     **/
    public List<HdcAddHouseTypeImgKeyPathRequest> keyPaths;
    /**
     * 实勘等级 VR实勘 3> 摄影师实勘 2>业务员实勘 1 >租实勘 -1；
     **/
    public Integer grade;
    /**
     * 房间号
     **/
    public String roomNo;

//    /**
//     * 室数
//     **/
//    public Integer roomNumber;
//
//    /**
//     * 厅数
//     **/
//    public Integer hallNumber;
//
//    /**
//     * 卫数
//     **/
//    public Integer toiletNumber;
//
//    /**
//     * 阳台数
//     **/
//    public Integer balconyNumber;
//
//    /**
//     * 建筑面积
//     **/
//    public BigDecimal buildingArea;
//
//    /**
//     * 实用面积
//     **/
//    public BigDecimal actualArea;

    /**
     * 修改人信息
     **/
    public String userNo;
    /**
     * 修改人信息
     **/
    public String userName;
}
