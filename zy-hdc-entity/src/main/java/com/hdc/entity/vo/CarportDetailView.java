package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CarportDetailView {

    public CarportDetailView(String _carportCode, Integer _buildingID){
        carportCode=_carportCode;
        buildingID=_buildingID;
    }


    private String carportCode;

    private Integer buildingID;
}
