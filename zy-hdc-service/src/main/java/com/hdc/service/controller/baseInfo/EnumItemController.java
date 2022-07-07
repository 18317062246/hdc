package com.hdc.service.controller.baseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.enumItem.*;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.EnumItemRelationPo;
import com.hdc.service.service.baseInfo.EnumItemService;
import com.hdc.service.service.dubbo.APermissionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 枚举项
 * */
@Slf4j
@Controller
@RequestMapping("enumItem")
@Api(tags="枚举项")
public class EnumItemController {
    @Autowired
    private EnumItemService enumItemService;
    @Autowired
    private APermissionService aPermissionService;

    @ApiOperation(value = "批量添加枚举项")
    @PostMapping("batchAddEnumItem")
    @ResponseBody
    public DataResult<Boolean> batchAddEnumItem(@RequestBody BatchAddEnumItemRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.batchAddEnumItem(request));
    }

    @ApiOperation(value = "批量修改、删除枚举项")
    @PostMapping("batchDeleteAndUpdateEnumItem")
    @ResponseBody
    public DataResult<Boolean> batchDeleteAndUpdateEnumItem(@RequestBody BatchDeleteAndUpdateEnumItemRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.batchDeleteAndUpdateEnumItem(request));
    }

    @ApiOperation(value = "枚举项搜索")
    @PostMapping("searchEnumItem")
    @ResponseBody
    public DataResult<List<EnumItemPo>> searchEnumItem(@RequestBody SearchEnumItemRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(enumItemService.searchEnumItem(request));
    }

    @ApiOperation(value = "检查枚举项名字是否存在")
    @PostMapping("checkEnumItemName")
    @ResponseBody
    public DataResult<Boolean> checkEnumItemName(@RequestBody CheckEnumItemNameRequest request) {
        return DataResult.Success(enumItemService.checkEnumItemName(request));
    }

    @ApiOperation(value = "枚举项关联关系搜索")
    @PostMapping("searchEnumItemRelationByCriteria")
    @ResponseBody
    public DataResult<List<EnumItemRelationPo>> searchEnumItemRelationByCriteria(@RequestBody SearchEnumItemRelationByCriteriaRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.searchEnumItemRelationByCriteria(request));
    }

    @ApiOperation(value = "枚举项关联关系修改")
    @PostMapping("updateEnumItemRelationList")
    @ResponseBody
    public DataResult<Integer> updateEnumItemRelationList(@RequestBody UpdateEnumItemRelationListRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.sys-dictionary") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(enumItemService.updateEnumItemRelationList(request));
    }
}
