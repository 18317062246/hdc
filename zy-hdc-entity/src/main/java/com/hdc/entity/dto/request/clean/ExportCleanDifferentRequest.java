package com.hdc.entity.dto.request.clean;

import lombok.Data;

/**
*导出清洗结果
**/
@Data
public class ExportCleanDifferentRequest {
    /**
     * 楼盘id
     **/
    public Integer estateId;
}