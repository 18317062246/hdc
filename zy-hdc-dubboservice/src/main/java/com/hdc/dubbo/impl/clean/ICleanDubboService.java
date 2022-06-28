package com.hdc.dubbo.impl.clean;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.clean.*;
import com.hdc.entity.dto.response.clean.ImportEstateResult;
import com.hdc.entity.po.clean.CleanDataDifferentPo;
import com.hdc.entity.po.clean.CleanDataDifferentResultPo;
import com.hdc.entity.po.clean.CleanPo;
import io.swagger.annotations.ApiOperation;

import java.util.List;

/**
 * 清洗工具服务
 * */
public interface ICleanDubboService {

    /**
     * 搜索清洗工具列表
     */
    DataResult<PageInfo<CleanPo>> searchClean(SearchCleanRequest request);

    /**
     * 导入清洗数据 ImportCleanData
     */
    DataResult<ImportEstateResult> importCleanData(ImportCleanDataRequest request);

    /**
     * 对比结果
     */
    DataResult<List<CleanDataDifferentPo>> cleanDataDifferent(CleanDataDifferentRequest request);

    /**
     * 获取单个清洗楼盘详情
     */
    DataResult<CleanPo> getCleanEstateByEstateID(GetCleanEstateByEstateIDRequest request);

    /**
     * 导出清洗结果
     */
    CleanDataDifferentResultPo exportCleanDifferent(ExportCleanDifferentRequest request);
}