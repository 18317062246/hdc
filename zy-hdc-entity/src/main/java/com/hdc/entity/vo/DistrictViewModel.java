package com.hdc.entity.vo;

import lombok.Data;

@Data
public class DistrictViewModel {
    /**
     * 行政区id
     */
    public Integer DistrictID;

    /**
     * 行政区名字
     */
    public String DistrictName ;
    /**
     * 经度
     */
    public Double Longitudes;

    /**
     * 纬度
     */
    public Double Latitudes ;
    /**
     * 顺序
     */
    public Integer Sequence ;

    /**
     * 是否官网显示
     */
    public Boolean ShowInWeb;

    /**
     * 创建时间（时间戳）
     */
    public Long CreateTime ;

    /**
     * 更新时间（时间戳）
     */
    public Long UpdateTime ;
}
