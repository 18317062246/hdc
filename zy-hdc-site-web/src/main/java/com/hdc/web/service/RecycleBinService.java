package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecycleBinService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    /**
     * 回收站搜索
     * @param request
     *
     */
    public DataResult<PageInfo<RecycleBinPo>> searchByCriteria (SearchRecycleBinRequest request){
        DataResult<PageInfo<RecycleBinPo>> result = new DataResult<>();
        result= restTemplateUtils.post(HdcServiceUrls.URL_RECYCLEBIN_SEARCHRECYCLEBIN,request,result.getClass());
        return result;
    }

    public DataResult<Integer> batchDeleteHouse (BatchDeleteHouseRequest request){
        DataResult<Integer> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_RECYCLEBIN_BATCHDELETEHOUSE,request,result.getClass());
        return result;
    }

    public DataResult<Integer> batchRestoreHouse (BatchRestoreHouseRequest request){
        DataResult<Integer> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_RECYCLEBIN_BATCHRESTOREHOUSE,request,result.getClass());
        return result;
    }


}
