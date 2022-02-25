package com.hdc.entity.dto.request.EnumItem;

import lombok.Data;

import java.util.List;

/**
 * 搜索枚举项
 * */
@Data
public class UpdateEnumItemRelationListRequest {

    /**
     * 枚举项id
     */
    public Integer id;

    /**
     * 关联项id列表
     */
    public List<Integer> relationIdList;
}
