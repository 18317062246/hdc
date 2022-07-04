package com.hdc.dubbo.impl.baseinfo;

import com.hdc.entity.dto.DataResult;

/**
 * 第三方业务相关服务
 * */
public interface IThirdBusinessDubboService {
    DataResult<String> getAnjukeToken();
}
