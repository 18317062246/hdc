package com.hdc.service.controller.baseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.service.service.baseInfo.ThirdBusinessService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 街道服务
 * */
@Slf4j
@Controller
@RequestMapping("thirdbusiness")
public class ThirdBusinessController {
    @Autowired
    private ThirdBusinessService thirdBusinessService;

    /**
     * 获取安居客Token
     */
    @ApiOperation(value = "获取安居客Token")
    @PostMapping("getAnjukeToken")
    @ResponseBody
    public DataResult<String> getAnjukeToken() {
        return DataResult.Success(thirdBusinessService.getAnjukeToken());
    }
}