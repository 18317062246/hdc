package com.hdc.service.service.aplus;

import com.alibaba.druid.support.json.JSONUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.aplus.APlusAuthorizedUserRequest;
import com.hdc.entity.dto.request.aplus.APlusNavigationRequest;
import com.hdc.entity.dto.request.aplus.APlusRefreshSysParamRequest;
import com.hdc.entity.dto.request.aplus.BatchRecoverHouseRequest;
import com.hdc.entity.po.aplus.*;
import com.hdc.service.config.ServiceAppConfig;
import com.hdc.service.utils.RestTemplateUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 调用A+服务接口
 * */
@Service
public class APlusService {
    @Autowired
    private ServiceAppConfig serviceAppConfig;

    @Autowired
    private RestTemplateUtils restTemplateUtils;

//    /**
//     * A+用户权限验证
//     */
//    public Boolean aPlusAuthorizedUser(APlusAuthorizedUserRequest request) {
//
//        if (CollectionUtils.isEmpty(request.getAuthorizationList()) || StringUtils.isEmpty(request.getStaffNo())) {
//            throw new RuntimeException(ResultCode.APlusServiceParameterError.getCode().toString());
//        }
//        List<AplusApiResultPo<Boolean>> aPlusResult = new ArrayList<>();
//        request.getAuthorizationList().forEach(x -> {
//            NewsitePowerCheckRequestPo checkPo = new NewsitePowerCheckRequestPo();
//            checkPo.setCityName(serviceAppConfig.cityCname);
//            checkPo.setCorporationKeyId(serviceAppConfig.cityCorporationKeyId);
//            checkPo.setEmployeeNo(request.getStaffNo());
//            checkPo.setPowerKey(x);
//            String result = restTemplateUtils.postReturnString(serviceAppConfig.URL_APlusRoleApi + "newsite-power-check", JSONObject.toJSONString(checkPo));
//            if (!StringUtils.isEmpty(result)) {
//                try {
//                    aPlusResult.add(JSON.parseObject(result, new AplusApiResultPo<Boolean>().getClass()));
//                } catch (Exception ex) {
//                    Throwable throwable = new Throwable(ex.getMessage());
//                    throw new RuntimeException(throwable);
//                }
//            }
//        });
//        if (!CollectionUtils.isEmpty(aPlusResult) && aPlusResult.stream().filter(x -> x.result).count() > 0) {
//            return true;
//        }
//        throw new RuntimeException(ResultCode.APlusAuthorizedUserFail.getCode().toString());
//    }

//    /**
//     * A+顶部导航
//     */
//    public List<NavigationBarsPo> aPlusNavigation(APlusNavigationRequest request) {
//        if (StringUtils.isEmpty(request.getUId()) || StringUtils.isEmpty(request.getDepartId())
//                || StringUtils.isEmpty(request.getDepartName()) || StringUtils.isEmpty(request.getUserName())
//                || StringUtils.isEmpty(request.getStaffNo())) {
//            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
//        }
//        NavigationBarsRequestPo po = new NavigationBarsRequestPo();
//        po.setUid(request.getUId());
//        po.setDepartId(request.getDepartId());
//        po.setDepartName(request.getDepartName());
//        po.setUName(request.getUserName());
//        po.setUserNo(request.getStaffNo());
//        po.setCorporationKeyId(serviceAppConfig.cityCorporationKeyId);
//        String result = restTemplateUtils.postReturnString(serviceAppConfig.URL_APlusApi + "navigations", JSONObject.toJSONString(po));
//        if (!StringUtils.isEmpty(result)) {
//            try {
//                AplusApiResultPo<List<NavigationBarsPo>> te = JSON.parseObject(result, new AplusApiResultPo<List<NavigationBarsPo>>().getClass());
//                if (te.getFlag()) {
//                    return te.getResult();
//                } else {
//                    Throwable throwable = new Throwable(te.getErrorMsg());
//                    throw new RuntimeException(throwable);
//                }
//            } catch (Exception ex) {
//                Throwable throwable = new Throwable(ex.getMessage());
//                throw new RuntimeException(throwable);
//            }
//        }
//        throw new RuntimeException(ResultCode.APlusServiceError.getCode().toString());
//    }

//    /**
//     * A+字典刷新
//     */
//    public String aPlusRefreshSysParam(APlusRefreshSysParamRequest request) {
//        SystemParameterRefreshRequestPo po = new SystemParameterRefreshRequestPo();
//        po.setCorporationKeyId(serviceAppConfig.cityCorporationKeyId);
//        String result = restTemplateUtils.postReturnString(serviceAppConfig.URL_APlusApi + "systemparameter-refresh", JSONObject.toJSONString(po));
//
//        if (!StringUtils.isEmpty(result)) {
//            try {
//                AplusApiResultPo<String> te = JSON.parseObject(result, new AplusApiResultPo<String>().getClass());
//                if (te.getFlag()) {
//                    return te.getResult();
//                } else {
//                    Throwable throwable = new Throwable(te.getErrorMsg());
//                    throw new RuntimeException(throwable);
//                }
//            } catch (Exception ex) {
//                Throwable throwable = new Throwable(ex.getMessage());
//                throw new RuntimeException(throwable);
//            }
//        }
//        throw new RuntimeException(ResultCode.APlusServiceError.getCode().toString());
//    }

    /**
     * 批量恢复房源接口
     */
    public String batchRecoverHouse(BatchRecoverHouseRequest request) {
        if (StringUtils.isEmpty(request.getEmployeeNo()) || CollectionUtils.isEmpty(request.getAplusIds())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        BatchRecoverHousePoRequest po = new BatchRecoverHousePoRequest();
        po.setKeyIds(new ArrayList<>());
        request.getAplusIds().forEach(x -> {
            BatchRecoverHouseItemPoRequest itemPoRequest = new BatchRecoverHouseItemPoRequest();
            itemPoRequest.setHouseKeyId(x);
            po.getKeyIds().add(itemPoRequest);
        });
        po.setEmployeeNo(request.getEmployeeNo());
        //po.setCorporationKeyId(serviceAppConfig.cityCorporationKeyId);

        String result = restTemplateUtils.postReturnString(serviceAppConfig.URL_APlusApi + "batch-recoverhouse", JSONObject.toJSONString(po));
        if (!StringUtils.isEmpty(result)) {
            try {
                AplusApiResultPo<String> te = JSON.parseObject(result, new AplusApiResultPo<String>().getClass());
                if (te.getFlag()) {
                    return te.getResult();
                } else {
                    Throwable throwable = new Throwable(te.getErrorMsg());
                    throw new RuntimeException(throwable);
                }
            } catch (Exception ex) {
                Throwable throwable = new Throwable(ex.getMessage());
                throw new RuntimeException(throwable);
            }
        }
        throw new RuntimeException(ResultCode.APlusServiceError.getCode().toString());
    }
}