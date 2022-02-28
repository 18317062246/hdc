package com.hdc.entity.dto.request.street;

import lombok.Data;

/**
*街道搜索
**/
@Data
public class SearchStreetRequest {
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
