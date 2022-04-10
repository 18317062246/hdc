package com.hdc.entity.vo;

import lombok.Data;

@Data
public class EstateFrameInfoView {
    public EstateFrameInfoView(Integer _buildingID,String _buildingName){
        buildingID=_buildingID;
        buildingName=_buildingName;
    }

    private Integer buildingID;

    private String buildingName;
}
