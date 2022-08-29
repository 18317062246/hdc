package com.hdc.service.controller.aplus;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.aplus.BatchRecoverHouseRequest;
import com.hdc.service.service.aplus.APlusService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/*
 * 调用A+服务
 * */
@Slf4j
@Controller
@RequestMapping("APlus")
@Api(tags  = "调用A+")
public class APlusController {
    @Autowired
    private APlusService aPlusService;

//    @ApiOperation(value = "批量恢复房源接口")
//    @PostMapping("batchRecoverHouse")
//    @ResponseBody
//    public DataResult<String> batchRecoverHouse(BatchRecoverHouseRequest request) {
//        return DataResult.Success(aPlusService.batchRecoverHouse(request));
//    }
}
