package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CommunityInfoView {
    public CommunityInfoView(Integer _estateID, String _estateName, Integer _estateSchoolNum){
        estateName=_estateName;
        estateSchoolNum=_estateSchoolNum;
        estateID=_estateID;
    }

    /**
     * 楼盘id
     */
    private Integer estateID ;
    /**
     * 楼盘名称
     */
    private String estateName ;

    /**
     * 行政区
     */
    private String districtName;

    /**
     * 地理片区
     */
    private String businessZoneName;

    /**
     * 地址
     */
    private String detailAddress;

    /**
     * 物业用途
     */
    private String propertyUsage;

    /**
     * 栋座数
     */
    private Integer buildingNum ;

    /**
     * 总户数
     */
    private Integer propertyNumber;

    /**
     * 照片
     */
    private Integer imgNum;

    /**
     * 对口学校
     */
    private Integer estateSchoolNum;
}
