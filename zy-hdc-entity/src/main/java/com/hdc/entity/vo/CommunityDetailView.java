package com.hdc.entity.vo;

import lombok.Data;

import java.util.Date;

@Data
public class CommunityDetailView {

    public CommunityDetailView(String _estateName,String _detailAddress,Integer _districtID,Integer _cityID){
        estateName=_estateName;
        detailAddress=_detailAddress;
        districtID=_districtID;
        cityID=_cityID;
    }

    private Integer estateID;

    /**
     * 楼盘别名
     */
    private String estateAlias;

    /**
     * 大盘名称
     */
    private String estateName;


    /**
     * 物业用途
     */
    public Integer propertyUsage ;

    /**
     * 竣工年代
     */
    public Date completeYear ;

    /**
     * 楼盘地址
     */
    private String detailAddress;

    /**
     * 宗地号
     */
    public String landNumber;

    private Integer districtID;
    private Integer zoneID;
    private Integer gscopeID;
    private Integer cityID;
    private Integer webDistrictID;
}
