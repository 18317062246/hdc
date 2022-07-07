package com.hdc.service.controller.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.service.service.baseInfo.RecycleBinService;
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
 * 回收站服务接口
 * */
@Slf4j
@Controller
@RequestMapping("recycleBin")
@Api(tags="回收站")
public class RecycleBinController {
    @Autowired
    private RecycleBinService recycleBinService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 回收站搜索
     */
    @ApiOperation(value = "回收站搜索")
    @PostMapping("searchRecycleBin")
    @ResponseBody
    public DataResult<PageInfo<RecycleBinPo>> searchRecycleBin(@RequestBody SearchRecycleBinRequest request) {
        if (aPermissionService.verifyPermissions("nav.hdc.recycle-bin") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(recycleBinService.searchRecycleBin(request));
    }

    /**
     * 回收站搜索
     */
    @ApiOperation(value = "回收站搜索")
    @PostMapping("searchRecycleBins")
    @ResponseBody
    public DataResult<List<RecycleBinPo>> searchRecycleBins(@RequestBody SearchRecycleBinRequest request) {
        List<RecycleBinPo> recycleBinPos = recycleBinService.searchRecycleBins(request);
        DataResult<List<RecycleBinPo>> result= DataResult.Success(recycleBinPos);
        result.total = recycleBinPos.size() > 0 ? recycleBinPos.get(0).getTotalCount() : 0;
        return result;
    }

    /**
     * 批量删除房源
     */
    @ApiOperation(value = "批量删除房源")
    @PostMapping("batchDeleteHouse")
    @ResponseBody
    public DataResult<Integer> batchDeleteHouse(@RequestBody BatchDeleteHouseRequest request) {
        if (aPermissionService.verifyPermissions("hdc.recycle-bin.house.delete") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(recycleBinService.batchDeleteHouse(request));
    }

    /**
     * 批量恢复房源
     */
    @ApiOperation(value = "批量恢复房源")
    @PostMapping("batchRestoreHouse")
    @ResponseBody
    public DataResult<Integer> batchRestoreHouse(@RequestBody BatchRestoreHouseRequest request) {
        if (aPermissionService.verifyPermissions("hdc.recycle-bin.house.recovery") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(recycleBinService.batchRestoreHouse(request));
    }
}