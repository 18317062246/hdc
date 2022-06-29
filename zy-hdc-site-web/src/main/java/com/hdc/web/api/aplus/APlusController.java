package com.hdc.web.api.aplus;

import com.hdc.dubbo.impl.aplus.IAPlusDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.aplus.BatchRecoverHouseRequest;
import com.hdc.utils.ConstantUtils;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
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
public class APlusController {

    @DubboReference(interfaceClass = IAPlusDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAPlusDubboService iaPlusDubboService;

    @ApiOperation(value = "批量恢复房源接口")
    @PostMapping("batchRecoverHouse")
    @ResponseBody
    public DataResult<String> batchRecoverHouse(BatchRecoverHouseRequest request) {
        return iaPlusDubboService.batchRecoverHouse(request);
    }
}