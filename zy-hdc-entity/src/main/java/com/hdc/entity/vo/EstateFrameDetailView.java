package com.hdc.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
public class EstateFrameDetailView {

    public EstateFrameDetailView(String _estateName,Integer _districtID, Integer _cityID,String _cbx1){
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
     * 楼盘产证名
     */
    private String certName ;

    private String districtName;

    /**
     * 地理片区名称
     **/
    public String zoneName;
    /**
     * 楼盘编码
     **/
    public String estateCode;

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

    private String detailAddress;

    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    private Date completeYear;

    private Integer districtID;
    private Integer zoneID;
    private Integer gscopeID;
    private Integer cityID;
    private Integer webDistrictID;
    private List<Integer> propertyUsageIDs;

    private String sinaName;
    private String sofangName;
    private String anjukeName;

    private String cbx1;
    private String cbx2;
    private String cbx3;
    private String cbx4;
    private String cbx5;
}
