package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.store.*;
import com.hdc.entity.po.baseInfo.StorePo;
import org.springframework.stereotype.Service;

/**
 * 门店服务
 * */
@Service
public class StoreService {

    /**
     * 门店搜索
     */
    public PageInfo<StorePo> searchStore(SearchStoreRequest request) {
        return null;
    }

    /**
     * 检查门店名是否重复
     */
    public boolean checkStoreName(CheckStoreNameRequest request) {
        return false;
    }

    /**
     * 根据门店id删除门店信息
     */
    public Integer deleteStore(DeleteStoreRequest request) {
        return 0;
    }

    /**
     * 添加门店信息
     */
    public Integer addStore(AddStoreRequest request) {
        return 0;
    }

    /**
     * 修改门店信息
     */
    public Integer updateStore(UpdateStoreRequest request) {
        return 0;
    }

    /**
     * 根据id查找门店信息
     */
    public StorePo getStoreById(GetStoreByIdRequest request) {
        return null;
    }
}
