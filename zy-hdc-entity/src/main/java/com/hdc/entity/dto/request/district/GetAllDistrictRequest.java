package com.hdc.entity.dto.request.district;
import com.hdc.entity.dto.BaseSearch;
import lombok.Data;

/**
 * 行政区搜索
 * */
@Data
public class GetAllDistrictRequest {
    public String districtNameMatch;
    /**
     * 城市ID
     * */
    public Integer cityID;;
}
