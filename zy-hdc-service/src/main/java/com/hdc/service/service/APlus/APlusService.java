package com.hdc.service.service.APlus;

import com.hdc.entity.dto.request.APlus.APlusAuthorizedUserRequest;
import com.hdc.entity.dto.request.APlus.APlusNavigationRequest;
import com.hdc.entity.dto.request.APlus.APlusRefreshSysParamRequest;
import com.hdc.entity.dto.request.APlus.BatchRecoverHouseRequest;
import com.hdc.entity.po.APlus.NavigationBars;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 调用A+服务接口
 * */
@Service
public class APlusService {
    /**
     * A+用户权限验证
     */
    public Boolean aPlusAuthorizedUser(APlusAuthorizedUserRequest request) {
        return false;
    }

    /**
     * A+顶部导航
     */
    public List<NavigationBars> aPlusNavigation(APlusNavigationRequest request) {
        return new ArrayList<>();
    }

    /**
     * A+字典刷新
     */
    public String aPlusRefreshSysParam(APlusRefreshSysParamRequest request) {
        return "";
    }

    /**
     * 批量恢复房源接口
     */
    public String batchRecoverHouse(BatchRecoverHouseRequest request) {
        return "";
    }
}