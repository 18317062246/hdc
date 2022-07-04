package com.hdc.service.dubbo.baseInfo;

import com.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.service.service.baseInfo.ThirdBusinessService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 第三方服务
 * */
@Component
@DubboService(interfaceClass = IThirdBusinessDubboService.class)
public class ThirdBusinessDubboService implements IThirdBusinessDubboService {
    @Autowired
    private ThirdBusinessService thirdBusinessService;

    /**
     * 获取安居客Token
     */
    @Override
    public DataResult<String> getAnjukeToken() {
        return DataResult.Success(thirdBusinessService.getAnjukeToken());
    }
}