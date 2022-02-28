package com.hdc.service.service.clean;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.clean.*;
import com.hdc.entity.dto.response.clean.ImportEstateResult;
import com.hdc.entity.po.baseInfo.CleanPo;
import com.hdc.entity.po.clean.CleanDataDifferentPo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 清洗工具服务
 * */
@Service
public class CleanService {

    /**
     * 搜索清洗工具列表
     */
    public PageInfo<List<CleanPo>> searchClean(SearchCleanRequest request) {
        return null;
    }

    /**
     * 导入清洗数据 ImportCleanData
     */
    public ImportEstateResult importCleanData(ImportCleanDataRequest request) {
        return null;
    }

    /**
     * 对比结果
     */
    public PageInfo<CleanDataDifferentPo> cleanDataDifferent(CleanDataDifferentRequest request) {
        return null;
    }

    /**
     * 获取单个清洗楼盘详情
     */
    public CleanPo getCleanEstateByEstateID(GetCleanEstateByEstateIDRequest request) {
        return null;
    }

    /**
     * 导出清洗结果
     */
    public String exportCleanDifferent(ExportCleanDifferentRequest request) {
        return null;
    }
}
