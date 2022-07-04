package com.hdc.web.service;

import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.ApiDataResult;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.hdc.entity.dto.request.third.A_HouseTypeImgReguest;
import com.hdc.entity.po.third.HouseTypeImgThirdPo;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.List;

@Service
public class AuthorizedUserService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    public DataResult<String> Login(AuthorizeUserLoginRequest request) {
        DataResult<String> result = new DataResult<String>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_USER_LOGIN, request, result.getClass());

//        A_HouseTypeImgReguest a_houseTypeImgReguest = new A_HouseTypeImgReguest();
//        a_houseTypeImgReguest.setEstateKeyId("F6D943A8-5150-C798-76E7-08D4C509EEA1");
//        ApiDataResult<List<HouseTypeImgThirdPo>> houseTypeImgs = new ApiDataResult<>();
//        houseTypeImgs = restTemplateUtils.postHDC("/json/reply/A_HouseTypeImgReguest", a_houseTypeImgReguest, houseTypeImgs.getClass())
        return result;
    }

    public DataResult<HashMap<String, Boolean>> verifyPermissions(@RequestBody VerifyPermissionsRequest request) {
        DataResult<HashMap<String, Boolean>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_AUTHORIZEDUSER_VERIFYPERMISSIONS, request, result.getClass());
        return result;
    }
}
