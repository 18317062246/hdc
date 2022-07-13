package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IShopZoneDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.shopZone.*;
import com.hdc.entity.po.baseInfo.ShopZonePo;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IShopZoneDubboService.class)
public class ShopZoneDubboService implements IShopZoneDubboService {


    /**
     * 添加工商铺片区
     *
     * @param request
     */
    @Override
    public DataResult<Integer> addShopZone(AddOrUpdateShopZoneRequest request) {
        return null;
    }

    /**
     * 更新工商铺片区
     *
     * @param request
     */
    @Override
    public DataResult<Integer> updateShopZone(AddOrUpdateShopZoneRequest request) {
        return null;
    }

    /**
     * 根据工商铺片区id删除工商铺片区信息
     *
     * @param request
     */
    @Override
    public DataResult<Integer> deleteShopZone(DeleteShopZoneRequest request) {
        return null;
    }

    /**
     * 检查工商铺片区名字是否存在
     *
     * @param request
     */
    @Override
    public DataResult<Boolean> checkShopZoneName(CheckShopZoneNameRequest request) {
        return null;
    }

    /**
     * 搜索工商铺片区
     *
     * @param request
     */
    @Override
    public DataResult<PageInfo<ShopZonePo>> searchShopZone(SearchShopZoneRequest request) {
        return null;
    }

    /**
     * 查询工商铺片区信息
     *
     * @param request
     */
    @Override
    public DataResult<ShopZonePo> getShopZoneById(GetShopZoneByIdRequest request) {
        return null;
    }
}
