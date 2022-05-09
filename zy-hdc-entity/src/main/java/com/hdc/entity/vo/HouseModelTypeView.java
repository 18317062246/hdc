package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class HouseModelTypeView {
    public HouseModelTypeView(String _houseModelTypeName){
        houseModelTypeName=_houseModelTypeName;

    }


    private Integer houseModelTypeID;

    private String houseModelTypeName;
}
