package com.hdc.entity.vo;

import lombok.Data;

@Data
public class EstateFrameBuildingInfoView {
    public EstateFrameBuildingInfoView(Integer _buildingID, String _buildingName,Integer _propertyUsage){
        buildingID=_buildingID;
        buildingName=_buildingName;
        propertyUsage=_propertyUsage;
    }

    private Integer buildingID;

    private String buildingName;

    private Integer propertyUsage;
}
