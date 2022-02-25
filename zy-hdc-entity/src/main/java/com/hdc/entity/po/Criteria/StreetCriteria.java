package com.hdc.entity.po.Criteria;

import lombok.Data;

@Data
public class StreetCriteria {
    public Integer streetID;
    public Integer cityID;
    public Integer districtID;
    public Integer gscopeID;
    /**
     * 名称
     **/
    public String streetName;
    /**
     * 全拼音
     **/
    public String streetNameFullPY;
}