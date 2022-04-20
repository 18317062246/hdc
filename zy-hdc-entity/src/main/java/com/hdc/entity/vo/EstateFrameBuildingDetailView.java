package com.hdc.entity.vo;

import lombok.Data;

@Data
public class EstateFrameBuildingDetailView {

    public EstateFrameBuildingDetailView(String _buildingName, String _floorNum, String _propertyUsage){
        buildingName=_buildingName;
        floorNum=_floorNum;
        propertyUsage=_propertyUsage;

    }


    private String buildingName;

    private String floorNum;


    private String propertyUsage;

    private String cbx1;
}
