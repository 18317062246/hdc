package com.hdc.entity.dto.request.clean;

import com.hdc.entity.po.criteria.BaseCriteria;
import lombok.Data;

/**
*导出清洗结果
**/
@Data
public class ExportCleanDifferentRequest extends BaseCriteria {
    /**
     * 楼盘id
     **/
    public Integer estateId;

    @Override
    public String orderBySQL() {
        return null;
    }
}