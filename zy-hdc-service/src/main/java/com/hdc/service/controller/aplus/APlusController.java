package com.hdc.service.controller.aplus;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.aplus.APlusAuthorizedUserRequest;
import com.hdc.entity.dto.request.aplus.APlusNavigationRequest;
import com.hdc.entity.dto.request.aplus.APlusRefreshSysParamRequest;
import com.hdc.entity.dto.request.aplus.BatchRecoverHouseRequest;
import com.hdc.entity.po.aplus.NavigationBarsPo;
import com.hdc.service.service.aplus.APlusService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/*
 * 调用A+服务
 * */
@Slf4j
@Controller
@RequestMapping("APlus")
public class APlusController {
    @Autowired
    private APlusService aPlusService;

//    @ApiOperation(value = "A+用户权限验证")
//    @PostMapping("APlusAuthorizedUser")
//    @ResponseBody
//    public DataResult<Boolean> APlusAuthorizedUser(APlusAuthorizedUserRequest request) {
//        return DataResult.Success(aPlusService.aPlusAuthorizedUser(request));
//    }

//    @ApiOperation(value = "A+顶部导航")
//    @PostMapping("APlusNavigation")
//    @ResponseBody
//    public DataResult<List<NavigationBarsPo>> APlusNavigation(APlusNavigationRequest request) {
//        return DataResult.Success(aPlusService.aPlusNavigation(request));
//    }
//
//    @ApiOperation(value = "A+字典刷新")
//    @PostMapping("APlusRefreshSysParam")
//    @ResponseBody
//    public DataResult<String> APlusRefreshSysParam(APlusRefreshSysParamRequest request) {
//        return DataResult.Success(aPlusService.aPlusRefreshSysParam(request));
//    }

    @ApiOperation(value = "批量恢复房源接口")
    @PostMapping("batchRecoverHouse")
    @ResponseBody
    public DataResult<String> batchRecoverHouse(BatchRecoverHouseRequest request) {
        return DataResult.Success(aPlusService.batchRecoverHouse(request));
    }
}
