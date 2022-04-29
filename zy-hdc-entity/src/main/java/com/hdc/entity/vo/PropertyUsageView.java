package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PropertyUsageView {
    public PropertyUsageView(Integer _propertyUsageID,String _propertyUsageName){
        propertyUsageID=_propertyUsageID;
        propertyUsageName=_propertyUsageName;
    }

    private Integer propertyUsageID;

    private String propertyUsageName;
}
