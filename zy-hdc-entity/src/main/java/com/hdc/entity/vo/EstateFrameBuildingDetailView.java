package com.hdc.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hdc.entity.constants.JwtConstants;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
public class EstateFrameBuildingDetailView {

    public EstateFrameBuildingDetailView(String _buildingName, String _floorNum, String _propertyUsage){
        buildingName=_buildingName;
        floorNum=_floorNum;
        propertyUsage=_propertyUsage;

    }

    private Long buildingID;

    private String districtName;

    private String zoneName;

    private String estateName;

    private Integer estateID;

    private String buildingName;

    private Integer roomCount;

    private String floorNum;

    /**
     * 房号规则
     **/
    public Integer roomNoRule;

    /**
     * 总层数
     **/
    public Integer totalFloors;

    /**
     * 竣工年份
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date completeYear;

    /**
     * 起始层
     **/
    public Integer startFloor;

    private String propertyUsage;

    /**
     * 栋座产权名
     **/
    public String certName;

    /**
     * 禁止新增
     **/
    public String cbxDenyAdd;



    /**
     * 禁止删除
     **/
    public String cbxDenyDelete;

    /**
     * 电梯对应的户数
     **/
    public Integer elevatorRoomNumber;

    /**
     * 地址
     **/
    public String address;
}
