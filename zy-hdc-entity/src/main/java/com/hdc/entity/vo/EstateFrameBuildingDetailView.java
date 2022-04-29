package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EstateFrameBuildingDetailView {

    public EstateFrameBuildingDetailView(String _buildingName, String _floorNum, String _propertyUsage){
        buildingName=_buildingName;
        floorNum=_floorNum;
        propertyUsage=_propertyUsage;

    }

    private String districtName;

    private String zoneName;

    private String estateName;

    private Integer estateID;

    private String buildingName;

    private Integer roomCount;

    private String floorNum;


    private String propertyUsage;

    private String cbx1;
}
