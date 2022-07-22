package com.hdc.service.controller.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.shopZone.*;
import com.hdc.entity.po.baseInfo.ShopZonePo;
import com.hdc.service.service.baseInfo.ShopZoneService;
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
 * 工商铺片区
 * */
@Slf4j
@Controller
@RequestMapping("shopZone")
@Api(tags = "工商铺片区")
public class ShopZoneController {
    @Autowired
    private ShopZoneService shopZoneService;
    @Autowired
    private APermissionService aPermissionService;

    @ApiOperation(value = "添加工商铺片区")
    @PostMapping("addShopZone")
    @ResponseBody
    public DataResult<Integer> addShopZone(@RequestBody AddOrUpdateShopZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.shop-region.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(shopZoneService.addShopZone(request));
    }

    @ApiOperation(value = "更新工商铺片区")
    @PostMapping("updateShopZone")
    @ResponseBody
    public DataResult<Integer> updateShopZone(@RequestBody AddOrUpdateShopZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.shop-region.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(shopZoneService.updateShopZone(request));
    }

    @ApiOperation(value = "根据工商铺片区id删除工商铺片区信息")
    @PostMapping("deleteShopZone")
    @ResponseBody
    public DataResult<Integer> deleteShopZone(@RequestBody DeleteShopZoneRequest request) {
        if (aPermissionService.verifyPermissions("hdc.sys-dictionary.shop-region.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }

        return DataResult.Success(shopZoneService.deleteShopZone(request));
    }


    @ApiOperation(value = "检查工商铺片区名字是否存在")
    @PostMapping("checkShopZoneName")
    @ResponseBody
    public DataResult<Boolean> checkShopZoneName(@RequestBody CheckShopZoneNameRequest request)
    {
        return DataResult.Success(shopZoneService.checkShopZoneName(request));
    }

    @ApiOperation(value = "搜索工商铺片区")
    @PostMapping("searchShopZone")
    @ResponseBody
    public DataResult<List<ShopZonePo>> searchShopZone(@RequestBody SearchShopZoneRequest request)
    {
        return DataResult.Success(shopZoneService.searchShopZone(request));
    }

    @ApiOperation(value = "搜索工商铺片区")
    @PostMapping("searchShopZonePage")
    @ResponseBody
    public DataResult<PageInfo<ShopZonePo>> searchShopZonePage(@RequestBody SearchShopZoneRequest request)
    {
        return DataResult.Success(shopZoneService.searchShopZonePage(request));
    }

    @ApiOperation(value = "根据城市id和片区id查询工商铺片区信息")
    @PostMapping("getShopZoneById")
    @ResponseBody
    public DataResult<ShopZonePo> getShopZoneById(@RequestBody GetShopZoneByIdRequest request)
    {
        return DataResult.Success(shopZoneService.getShopZoneById(request));
    }
}