package com.hdc.service.controller.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.store.*;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.service.service.baseInfo.StoreService;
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

/**
 * 门店服务
 * */
@Slf4j
@Controller
@RequestMapping("store")
@Api(tags="门店")
public class StoreController {

    @Autowired
    private StoreService storeService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 门店搜索
     */
    @ApiOperation(value = "门店搜索")
    @PostMapping("searchStore")
    @ResponseBody
    public DataResult<PageInfo<StorePo>> searchStore(@RequestBody SearchStoreRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.store.manager") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.searchStore(request));
    }

    /**
     * 检查门店名是否重复
     */
    @ApiOperation(value = "检查门店名是否重复")
    @PostMapping("checkStoreName")
    @ResponseBody
    public DataResult<Boolean> checkStoreName(@RequestBody CheckStoreNameRequest request) {
        return DataResult.Success(storeService.checkStoreName(request));
    }

    /**
     * 根据门店id删除门店信息
     */
    @ApiOperation(value = "根据门店id删除门店信息")
    @PostMapping("deleteStore")
    @ResponseBody
    public DataResult<Integer> deleteStore(@RequestBody DeleteStoreRequest request) {
        if (aPermissionService.verifyPermissions("hdc.store.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.deleteStore(request));
    }


    /**
     * 添加门店信息
     */
    @ApiOperation(value = "添加门店信息")
    @PostMapping("addStore")
    @ResponseBody
    public DataResult<Integer> addStore(@RequestBody AddStoreRequest request) {
        if (aPermissionService.verifyPermissions("hdc.store.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.addStore(request));
    }

    /**
     * 修改门店信息
     */
    @ApiOperation(value = "修改门店信息")
    @PostMapping("updateStore")
    @ResponseBody
    public DataResult<Integer> updateStore(@RequestBody UpdateStoreRequest request) {
        if (aPermissionService.verifyPermissions("hdc.store.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.updateStore(request));
    }


    /**
     * 根据id查找门店信息
     */
    @ApiOperation(value = "根据id查找门店信息")
    @PostMapping("getStoreById")
    @ResponseBody
    public DataResult<StorePo> getStoreById(@RequestBody GetStoreByIdRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.store.manager") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.getStoreById(request));
    }
}
