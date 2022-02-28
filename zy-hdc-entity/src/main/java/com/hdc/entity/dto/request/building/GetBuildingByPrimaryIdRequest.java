package com.hdc.entity.dto.request.building;

import lombok.Data;

@Data
public class GetBuildingByPrimaryIdRequest {
    /**
     * 获取id类型
     **/
    public String primaryId;
}
