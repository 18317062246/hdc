package com.hdc.entity.dto.request.building;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

/**
*获取楼盘和栋座端口值相同的栋座
**/
@Data
public class SearchBuildingByEstatePeerCompanyRequest extends BaseSearch {
    /**
     * 楼盘id
     **/
    public Integer estateId;
    /**
     * 端口项id
     **/
    public Integer enumItemId;
}