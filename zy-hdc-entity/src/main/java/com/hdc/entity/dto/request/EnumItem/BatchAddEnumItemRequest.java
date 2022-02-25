package com.hdc.entity.dto.request.EnumItem;

import com.hdc.entity.po.EnumItem.EnumItem;
import lombok.Data;

import java.util.List;

/**
 * 批量添加枚举项
 * */
@Data
public class BatchAddEnumItemRequest {
    /**
     * 枚举项列表
     * */
    public List<EnumItem> list;
}
