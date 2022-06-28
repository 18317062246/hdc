package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IStoreDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.store.*;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.service.service.baseInfo.StoreService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IStoreDubboService.class)
public class StoreDubboService implements IStoreDubboService {
    @Autowired
    private StoreService storeService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 门店搜索
     */
    @Override
    public DataResult<PageInfo<StorePo>> searchStore(SearchStoreRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.store.manager") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.searchStore(request));
    }

    /**
     * 检查门店名是否重复
     */
    @Override
    public DataResult<Boolean> checkStoreName(CheckStoreNameRequest request) {
        return DataResult.Success(storeService.checkStoreName(request));
    }

    /**
     * 根据门店id删除门店信息
     */
    @Override
    public DataResult<Integer> deleteStore(DeleteStoreRequest request) {
        if (aPermissionService.verifyPermissions("hdc.store.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.deleteStore(request));
    }


    /**
     * 添加门店信息
     */
    @Override
    public DataResult<Integer> addStore(AddStoreRequest request) {
        if (aPermissionService.verifyPermissions("hdc.store.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.addStore(request));
    }

    /**
     * 修改门店信息
     */
    @Override
    public DataResult<Integer> updateStore(UpdateStoreRequest request) {
        if (aPermissionService.verifyPermissions("hdc.store.manager.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.updateStore(request));
    }


    /**
     * 根据id查找门店信息
     */
    @Override
    public DataResult<StorePo> getStoreById(GetStoreByIdRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.store.manager") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(storeService.getStoreById(request));
    }
}
