package com.hdc.service.controller.BaseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.EnumItem.*;
import com.hdc.entity.po.EnumItem.EnumItem;
import com.hdc.entity.po.EnumItem.EnumItemRelation;
import com.hdc.service.service.BaseInfo.BusinessZoneService;
import com.hdc.service.service.BaseInfo.EnumItemService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

/**
 * 枚举项
 * */
@Slf4j
@Controller
@RequestMapping("enumItem")
public class EnumItemController {
    @Autowired
    private EnumItemService enumItemService;

    @ApiOperation(value = "批量添加枚举项")
    @PostMapping("batchAddEnumItem")
    @ResponseBody
    public DataResult<Integer> batchAddEnumItem(@RequestBody BatchAddEnumItemRequest request) {
        return DataResult.Success(enumItemService.batchAddEnumItem(request));
    }

    @ApiOperation(value = "批量修改、删除枚举项")
    @PostMapping("batchDeleteAndUpdateEnumItem")
    @ResponseBody
    public DataResult<Integer> batchDeleteAndUpdateEnumItem(@RequestBody BatchDeleteAndUpdateEnumItemRequest request) {
        return DataResult.Success(enumItemService.batchDeleteAndUpdateEnumItem(request));
    }

    @ApiOperation(value = "枚举项搜索")
    @PostMapping("searchEnumItem")
    @ResponseBody
    public DataResult<List<EnumItem>> searchEnumItem(@RequestBody SearchEnumItemRequest request) {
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
    public DataResult<List<EnumItemRelation>> searchEnumItemRelationByCriteria(@RequestBody SearchEnumItemRelationByCriteriaRequest request) {
        return DataResult.Success(enumItemService.searchEnumItemRelationByCriteria(request));
    }

    @ApiOperation(value = "枚举项关联关系修改")
    @PostMapping("updateEnumItemRelationList")
    @ResponseBody
    public DataResult<Integer> updateEnumItemRelationList(@RequestBody UpdateEnumItemRelationListRequest request) {
        return DataResult.Success(enumItemService.updateEnumItemRelationList(request));
    }
}
