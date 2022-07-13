package com.hdc.entity.dto.request.officeZone;

import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class SearchOfficeZoneRequest implements Serializable {

    /**
     * 写字楼片区名字匹配
     **/
    public String officeZoneNameMatch;

    /**
     * 工商铺战区名字匹配
     **/
    public String officeDistrictNameMatch;

    /**
     * 城市iD
     **/
    public Integer cityID;

    /**
     * 工商铺战区id
     **/
    public Integer officeDistrictID;

}
