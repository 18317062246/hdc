package com.hdc.apidubbo.dto.request;

import lombok.Data;

import java.util.List;

/**
 * 添加户型实勘图片，关联户型图
 **/
@Data
public class HdcAddHouseTypeImgBySurveyRequest {
    /**
     * 房间 keyid
     **/
    public String houseKeyId;
    /**
     * A+ 户型图ID
     **/
    public String aPlusHouseTypeImgKeyID;
    /**
     * 图片地址
     **/
    public List<String> imgPathList;
    /**
     * 实勘等级 VR实勘 3> 摄影师实勘 2>业务员实勘 1 >租实勘 -1；
     **/
    public Integer grade;
    /**
     * 房间号
     **/
    public String roomNo;

    /**
     * 修改人信息
     **/
    public String userNo;
    /**
     * 修改人信息
     **/
    public String userName;
}
