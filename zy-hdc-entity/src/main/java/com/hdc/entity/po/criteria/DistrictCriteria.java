package com.hdc.entity.po.criteria;

import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
 * 行政区搜索
 * */
@Data
public class DistrictCriteria extends BaseSearch implements Serializable {
    /**
     * 行政区名字匹配
     */
    public String districtNameMatch;

    public Integer cityID;


    /**
     * 排序
     **/
    public String orderBySQL = "Sequence ASC ,UpdateTime DESC";
}