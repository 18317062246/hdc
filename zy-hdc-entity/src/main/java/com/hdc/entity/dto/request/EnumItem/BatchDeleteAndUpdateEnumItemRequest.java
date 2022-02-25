package com.hdc.entity.dto.request.EnumItem;

import com.hdc.entity.po.EnumItem.EnumItem;
import lombok.Data;

import java.util.List;

/**
 * 根据枚举项id列表批量删除和更新枚举项
 * */
@Data
public class BatchDeleteAndUpdateEnumItemRequest {
    /**
    *枚举id
    **/
    public Integer enumID;
    /**
    *需要删除的枚举项id列表
    **/
    public List<Integer> itemIdList;
    /**
    *需要更新的枚举项列表
    **/
    public List<EnumItem> enumItemList;
}