package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.operationLog.OperationLogPo;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OpeartionLogService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    /**
     * 日志搜索
     * @param request
     *
     */
    public DataResult<PageInfo<OperationLogPo>> searchOperateLog (SearchOperationLogRequest request){
        DataResult<PageInfo<OperationLogPo>> result = new DataResult<>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_OPEARTIONLOG_SEARCHOPEARTIONLOG,request,result.getClass());
        return result;
    }

    /**
     * searchEnumItem
     *
     * @return
     */
    public DataResult<List<EnumItemPo>> searchEnumItem(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<List<EnumItemPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
        return result;
    }
}
