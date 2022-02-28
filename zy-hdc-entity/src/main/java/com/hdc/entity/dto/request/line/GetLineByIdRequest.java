package com.hdc.entity.dto.request.line;

import lombok.Data;

/**
*根据地铁线Id查找地铁线信息
**/
@Data
public class GetLineByIdRequest {
    /**
     * 地铁线Id
     **/
    public Integer lineId;
}