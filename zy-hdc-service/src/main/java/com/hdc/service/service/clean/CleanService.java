package com.hdc.service.service.clean;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.clean.*;
import com.hdc.entity.dto.response.clean.ImportEstateResult;
import com.hdc.entity.po.clean.CleanDataDifferentPo;
import com.hdc.entity.po.clean.CleanDataDifferentResultPo;
import com.hdc.entity.po.clean.CleanPo;
import com.hdc.entity.po.criteria.CleanCriteria;
import com.hdc.entity.po.criteria.CleanDataDifferentResultCriteria;
import com.hdc.service.config.UploadFileConfig;
import com.hdc.service.dao.clean.CleanDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 清洗工具服务
 * */
@Service
public class CleanService {
    @Autowired
    CleanDao cleanDao;
    @Autowired
    UploadFileConfig uploadFileConfig;
    /**
     * 搜索清洗工具列表
     */
    public PageInfo<CleanPo> searchClean(SearchCleanRequest request) {
        CleanCriteria cleanCriteria = new CleanCriteria();
        BeanUtils.copyProperties(request,cleanCriteria);
        return cleanDao.searchClean(cleanCriteria);
    }

    /**
     * 导入清洗数据 ImportCleanData
     */
    public ImportEstateResult importCleanData(ImportCleanDataRequest request) {
        return cleanDao.importCleanData(request);
    }

    /**
     * 对比结果
     */
    public List<CleanDataDifferentPo> cleanDataDifferent(CleanDataDifferentRequest request) {
        if(request.getEstateCode() == null){
            throw new RuntimeException(ResultCode.CleanNotFoundError.getCode().toString());
        }
        CleanDataDifferentResultCriteria cleanDataDifferentResultCriteria = new CleanDataDifferentResultCriteria();
        BeanUtils.copyProperties(request,cleanDataDifferentResultCriteria);
        return cleanDao.cleanDataDifferent(cleanDataDifferentResultCriteria);
    }

    /**
     * 获取单个清洗楼盘详情
     */
    public CleanPo getCleanEstateByEstateID(GetCleanEstateByEstateIDRequest request) {
        if(request.getEstateId() == null){
            throw new RuntimeException(ResultCode.CleanNotFoundError.getCode().toString());
        }
        return cleanDao.getCleanEstateByEstateID(request.getEstateId());
    }

    /**
     * 导出清洗结果
     */
    public CleanDataDifferentResultPo exportCleanDifferent(ExportCleanDifferentRequest request){
        CleanDataDifferentResultPo result = new CleanDataDifferentResultPo();
        CleanPo estate = cleanDao.getCleanEstateByEstateID(request.getEstateId());
        CleanDataDifferentResultCriteria cleanDataDifferentResultCriteria = new CleanDataDifferentResultCriteria();
        cleanDataDifferentResultCriteria.setEstateCode(estate.getEstateCode());
        cleanDataDifferentResultCriteria.setContrastType(0);
        List<CleanDataDifferentPo> roomNoDifferentList = cleanDao.cleanDataDifferent(cleanDataDifferentResultCriteria);
        cleanDataDifferentResultCriteria.setContrastType(1);
        List<CleanDataDifferentPo> builidingDifferentList = cleanDao.cleanDataDifferent(cleanDataDifferentResultCriteria);
        result.setRoomNoDifferentList(roomNoDifferentList);
        result.setBuilidingDifferentList(builidingDifferentList);
        return result;
    }
}
