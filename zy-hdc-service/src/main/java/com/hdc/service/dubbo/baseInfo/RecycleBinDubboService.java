package com.hdc.service.dubbo.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IRecycleBinDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.service.service.baseInfo.RecycleBinService;
import com.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IRecycleBinDubboService.class)
public class RecycleBinDubboService implements IRecycleBinDubboService {
    @Autowired
    private RecycleBinService recycleBinService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 回收站搜索
     */
    @Override
    public DataResult<PageInfo<RecycleBinPo>> searchRecycleBin(SearchRecycleBinRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.recycle-bin") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(recycleBinService.searchRecycleBin(request));
    }

    /**
     * 回收站搜索
     */
    @Override
    public DataResult<List<RecycleBinPo>> searchRecycleBins(SearchRecycleBinRequest request) {
        List<RecycleBinPo> recycleBinPos = recycleBinService.searchRecycleBins(request);
        DataResult<List<RecycleBinPo>> result = DataResult.Success(recycleBinPos);
        result.total = recycleBinPos.size() > 0 ? recycleBinPos.get(0).getTotalCount() : 0;
        return result;
    }

    /**
     * 批量删除房源
     */
    @Override
    public DataResult<Integer> batchDeleteHouse(BatchDeleteHouseRequest request) {
        if (aPermissionService.verifyPermissions("hdc.recycle-bin.house.delete") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(recycleBinService.batchDeleteHouse(request));
    }

    /**
     * 批量恢复房源
     */
    @Override
    public DataResult<Integer> batchRestoreHouse(BatchRestoreHouseRequest request) {
        if (aPermissionService.verifyPermissions("hdc.recycle-bin.house.recovery") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(recycleBinService.batchRestoreHouse(request));
    }
}
