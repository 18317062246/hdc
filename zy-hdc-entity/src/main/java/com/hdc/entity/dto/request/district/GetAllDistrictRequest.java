package com.hdc.entity.dto.request.district;
import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
 * 行政区搜索
 * */
@Data
public class GetAllDistrictRequest implements Serializable {
    public String districtNameMatch;
    /**
     * 城市ID
     * */
    public Integer cityID;;
}
