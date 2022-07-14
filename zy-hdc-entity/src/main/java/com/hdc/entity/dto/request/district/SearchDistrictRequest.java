package com.hdc.entity.dto.request.district;
import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
 * 行政区搜索
 * */
@Data
public class SearchDistrictRequest extends BaseSearch implements Serializable {

    public String districtNameMatch;

    /**
     * 城市ID
     * */
    public Integer cityID;;
}
