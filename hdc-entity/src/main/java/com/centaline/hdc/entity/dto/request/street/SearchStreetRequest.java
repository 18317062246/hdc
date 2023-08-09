package com.centaline.hdc.entity.dto.request.street;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
*街道搜索
**/
@Data
public class SearchStreetRequest extends BaseSearch {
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
