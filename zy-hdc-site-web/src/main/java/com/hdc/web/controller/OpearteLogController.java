package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.operationLog.OperationLogPo;
import com.hdc.entity.vo.PropertyUsageView;
import com.hdc.web.service.OpeartionLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("OpearteLog")
public class OpearteLogController {
    @Autowired
    OpeartionLogService opeartionLogService;

    @GetMapping("index")
    public String operateLog(Model model){
        return "operateLogManage/operateLogManage";
    }

    @PostMapping("searchOperateLog")
    @ResponseBody
    public DataResult<PageInfo<OperationLogPo>> searchOperateLog (@RequestBody SearchOperationLogRequest request){
        return opeartionLogService.searchOperateLog(request);
    }


    @PostMapping("enumItemList")
    @ResponseBody
    public DataResult<List<EnumItemPo>> queryPropertyUsageList(@RequestBody SearchEnumItemRequest request){
        DataResult<List<EnumItemPo>> results= opeartionLogService.searchEnumItem(request);
        return results;
    }
}
