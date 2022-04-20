package com.hdc.entity.vo;

import lombok.Data;

@Data
public class CarportInfoView {
    public CarportInfoView(String _carportCode){
        carportCode=_carportCode;
    }
    private String carportCode;
}
