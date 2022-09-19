package com.hdc.service.dubbo.baseInfo;

import com.hdc.dubbo.impl.baseinfo.IEnumItemDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.enumItem.*;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.EnumItemRelationPo;
import com.hdc.service.service.baseInfo.EnumItemService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IEnumItemDubboService.class)
public class EnumItemDubboService implements IEnumItemDubboService {
    @Autowired
    private EnumItemService enumItemService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 批量添加枚举项
     */
    @Override
    public DataResult<Boolean> batchAddEnumItem(BatchAddEnumItemRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.batchAddEnumItem(request));
    }

    /**
     * 批量修改、删除枚举项
     */
    @Override
    public DataResult<Boolean> batchDeleteAndUpdateEnumItem(BatchDeleteAndUpdateEnumItemRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.batchDeleteAndUpdateEnumItem(request));
    }

    /**
     * 枚举项搜索
     */
    @Override
    public DataResult<List<EnumItemPo>> searchEnumItem(SearchEnumItemRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(enumItemService.searchEnumItem(request));
    }

    /**
     * 检查枚举项名字是否存在
     */
    @Override
    public DataResult<Boolean> checkEnumItemName(CheckEnumItemNameRequest request) {
        return DataResult.Success(enumItemService.checkEnumItemName(request));
    }

    /**
     * 枚举项关联关系搜索
     */
    @Override
    public DataResult<List<EnumItemRelationPo>> searchEnumItemRelationByCriteria(SearchEnumItemRelationByCriteriaRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.searchEnumItemRelationByCriteria(request));
    }

    /**
     * 枚举项关联关系修改
     */
    @Override
    public DataResult<Integer> updateEnumItemRelationList(UpdateEnumItemRelationListRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.updateEnumItemRelationList(request));
    }
    
    /*
     * @Author huzq
     * @Description  根据ItemId搜索下级枚举项
     * @Date 11:17 2022/9/16
     * @Param [request]
     * @return com.hdc.entity.dto.DataResult<java.util.List<com.hdc.entity.po.enumItem.EnumItemPo>>
     **/
    @Override
    public DataResult<List<EnumItemPo>> searchRelationByItemID(SearchEnumItemRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(enumItemService.searchRelationByItemID(request));
    }

}