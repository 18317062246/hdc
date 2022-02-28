package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import org.springframework.stereotype.Service;

/**
 * 回收站服务接口
 * */
@Service
public class RecycleBinService {
    /**
     * 回收站搜索
     */
    public PageInfo<RecycleBinPo> searchRecycleBin(SearchRecycleBinRequest request) {
        return new PageInfo<>();
    }

    /**
     * 批量删除房源
     */
    public Integer batchDeleteHouse(BatchDeleteHouseRequest request) {
        return 0;
    }

    /**
     * 批量恢复房源
     */
    public Integer batchRestoreHouse(BatchRestoreHouseRequest request) {
        return 0;
    }
}
