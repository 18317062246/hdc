package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class GscopeView {
    public GscopeView(Integer _gscopeID,String _gscopeName){
        gscopeID=_gscopeID;
        gscopeName=_gscopeName;
    }
    /**
     * 板块ID
     */
    public Integer gscopeID;

    /**
     * 行政区ID
     */
    public Integer districtID;
    /**
     * 行政区名字
     */
    public String districtName;

    /**
     * 板块名字
     */
    public String gscopeName;

    /**
     * 经度
     */
    public Double longitudes;

    /**
     * 纬度
     */
    public Double latitudes;
    /**
     * 顺序
     */
    public Integer sequence ;

    /**
     * 是否官网显示
     */
    public Boolean showInWeb ;

    /**
     * 创建时间（时间戳）
     */
    public Long createTime ;

    /**
     * 更新时间（时间戳）
     */
    public Long updateTime ;
}
