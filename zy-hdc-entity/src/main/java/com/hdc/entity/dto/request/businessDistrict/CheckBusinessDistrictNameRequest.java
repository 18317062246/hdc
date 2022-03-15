package com.hdc.entity.dto.request.businessDistrict;

import lombok.Data;

/**
 * 检查业务地理片区名称是否存在
 * */
@Data
public class CheckBusinessDistrictNameRequest {
    /**
     * 片区名字匹配
     */
    public String businessDistrictName;
}
