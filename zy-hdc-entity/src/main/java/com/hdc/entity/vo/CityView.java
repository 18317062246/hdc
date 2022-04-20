package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CityView {
    public CityView(Integer _cityID,String _cityName){
        cityID=_cityID;
        cityName=_cityName;
    }


    private Integer cityID;


    private String cityName ;
}
