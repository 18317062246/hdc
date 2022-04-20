package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BusinessZoneView {
    public BusinessZoneView(Integer _zoneID,String _zoneName){
        zoneID=_zoneID;
        ZoneName=_zoneName;
    }

    /**
     * 营业片区ID
     */
    private Integer zoneID;

    /**
     * 片区名称
     */
    private String ZoneName;

    /**
     * 行政区名字
     */
    private String DistrictName;

    /**
     * 城市id
     */
    private Integer CityID;

    /**
     * 行政区id
     */
    private Integer DistrictID;

    /**
     * 顺序
     */
    private Integer Sequence;

    /**
     * 创建时间(时间戳)
     */
    private Long CreateTime;

    /**
     * 更新时间(时间戳)
     */
    private Long UpdateTime;
}
