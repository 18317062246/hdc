package com.hdc.entity.dto.request.enumItem;

import com.hdc.entity.po.enumItem.EnumItemPo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 批量添加枚举项
 * */
@Data
public class BatchAddEnumItemRequest implements Serializable {
    /**
     * 枚举项列表
     * */
    public List<EnumItemPo> list;
}
