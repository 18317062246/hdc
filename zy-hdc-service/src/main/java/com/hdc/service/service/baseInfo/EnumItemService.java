package com.hdc.service.service.baseInfo;

import com.hdc.entity.dto.request.enumItem.*;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.EnumItemRelationPo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 枚举Service
 * */
@Service
public class EnumItemService {

    /**
     * 批量添加枚举项
     */
    public Integer batchAddEnumItem(BatchAddEnumItemRequest request) {
        return 0;
    }

    /**
     * 批量修改、删除枚举项
     */
    public Integer batchDeleteAndUpdateEnumItem(BatchDeleteAndUpdateEnumItemRequest request) {
        return 0;
    }

    /**
     * 枚举项搜索
     */
    public List<EnumItemPo> searchEnumItem(SearchEnumItemRequest request) {
        return new ArrayList<>();
    }

    /**
     * 检查枚举项名字是否存在
     */
    public Boolean checkEnumItemName(CheckEnumItemNameRequest request) {
        return false;
    }

    /**
     * 枚举项关联关系搜索
     */
    public List<EnumItemRelationPo> searchEnumItemRelationByCriteria(SearchEnumItemRelationByCriteriaRequest request) {
        return new ArrayList<>();
    }

    /**
     * 枚举项关联关系修改
     */
    public Integer updateEnumItemRelationList(UpdateEnumItemRelationListRequest request) {
        return 0;
    }
}
