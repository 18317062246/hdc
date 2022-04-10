package com.hdc.entity.vo;

import lombok.Data;

@Data
public class EstateFrameDetailView {

    public EstateFrameDetailView(String _estateName,Integer _districtID, Integer _cityID,Boolean _cbx1){
        estateName=_estateName;
        cityID=_cityID;
        districtID=_districtID;
        cbx1=_cbx1;

    }

    private Integer estateID;

    /**
     * 楼盘别名
     */
    private String estateAlias;

    /**
     * 官网名称
     */
    private String webEstateName;


    /**
     * 楼盘名称
     */
    private String estateName;

    /**
     * 物业用途
     */
    private Integer propertyUsage ;

    /**
     * 楼盘产证名
     */
    private String certName ;

    /**
     * 大盘名称
     */
    private String communityName;

    /**
     * 宗地号
     */
    private String landNumber;

    /**
     * 指导均价
     */
    private Double avgPrice;

    /**
     * 房号规则
     */
    private String roomNoRule;

    /**
     * 行家对应楼盘
     */
    private String estateExpert;

    private Integer districtID;
    private Integer zoneID;
    private Integer gscopeID;
    private Integer cityID;
    private Integer webDistrictID;
    private Integer propertyUsageID;

    private String sinaName;
    private String sofangName;
    private String anjukeName;

    private Boolean cbx1;
    private Boolean cbx2;
    private Boolean cbx3;
    private Boolean cbx4;
    private Boolean cbx5;
}
