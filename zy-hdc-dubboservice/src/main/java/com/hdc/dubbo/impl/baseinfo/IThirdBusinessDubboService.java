package com.hdc.dubbo.impl.baseinfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.response.aplus.AplusDataResult;
import com.hdc.entity.dto.response.aplus.NavigationResponse;

import java.util.List;

/**
 * 第三方业务相关服务
 * */
public interface IThirdBusinessDubboService {
    DataResult<String> getAnjukeToken();

    AplusDataResult<List<NavigationResponse>> getNavigationForAplus();

    AplusDataResult<Boolean> loginForAplus();
}
