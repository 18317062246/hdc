package com.hdc.entity.vo;

import lombok.Data;

@Data
public class CityView {
    public CityView(Integer _cityID,String _cityName){
        cityID=_cityID;
        cityName=_cityName;
    }


    private Integer cityID;


    private String cityName ;
}
