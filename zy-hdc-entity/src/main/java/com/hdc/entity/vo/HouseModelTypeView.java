package com.hdc.entity.vo;

import lombok.Data;

@Data
public class HouseModelTypeView {
    public HouseModelTypeView(String _houseModelTypeName){
        houseModelTypeName=_houseModelTypeName;

    }



    private String houseModelTypeName;
}
