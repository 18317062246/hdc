package com.hdc.test.controller;

import com.alibaba.fastjson.JSON;
import com.hdc.apidubbo.dto.request.HdcHouseTypeImgReguest;
import com.hdc.apidubbo.dto.request.UpdateBuildingAndFloorByHouseAPlusIdRequest;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.hdc.apidubbo.entity.Constants;
import com.hdc.apidubbo.impl.IHdcDubboService;
import com.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.hdc.entity.dto.response.aplus.AplusDataResult;
import com.hdc.entity.dto.response.aplus.NavigationResponse;
import com.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/APlus")
public class APlusController {

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @DubboReference(interfaceClass = IHdcDubboService.class, registry = Constants.DUBBO_HDC)
    private IHdcDubboService iHdcDubboService;
    @DubboReference(interfaceClass = IThirdBusinessDubboService.class, registry = Constants.DUBBO_HDC)
    private IThirdBusinessDubboService iThirdBusinessDubboService;
    @RequestMapping("/navigation")
    public void navigation() {

        AplusDataResult<List<NavigationResponse>> result = iThirdBusinessDubboService.getNavigationForAplus();
        System.out.println("返回结果：" + result.getCode());
    }

    @RequestMapping("/updateBulideing")
    public void updateBulideing() {
        UpdateBuildingAndFloorByHouseAPlusIdRequest request = new UpdateBuildingAndFloorByHouseAPlusIdRequest();
        request.setHouseAPlusId("182A5E52-9D3A-416C-8A14-63EE4D01894A");
        request.setStairType("电梯");
        request.setElectricityType("商电");
        request.setWaterType("民水");
        HdcApiDataResult<Boolean> result = iHdcDubboService.updateBuildingAndFloorByHouseAPlusId(request);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }

    @RequestMapping("/houseTypeImg")
    public void houseTypeImg() {
        HdcHouseTypeImgReguest reguest = new HdcHouseTypeImgReguest();
        reguest.setEstateKeyId("411ACDE5-D3FC-4E22-8450-AC8D28B35700");
        HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> result = iHdcDubboService.houseTypeImg(reguest);

        System.out.println("返回结果：" + result.getResultNo() + result.getResult());

        reguest = new HdcHouseTypeImgReguest();
        reguest.setEstateKeyId("258FEEAE-4727-CDEA-7A4E-08D562D8F66F");
        result = iHdcDubboService.houseTypeImg(reguest);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());

        reguest = new HdcHouseTypeImgReguest();
        reguest.setHouseKeyId("4B7B5C7D-C0EB-4E33-A308-5C9EB7C17F2A");
        result = iHdcDubboService.houseTypeImg(reguest);

        System.out.println("返回结果：" + result.getResultNo() + result.getResult());

        reguest = new HdcHouseTypeImgReguest();
        reguest.setHouseKeyId("1ABDD2A2-210D-C5D9-6778-08D36E41EF46");
        result = iHdcDubboService.houseTypeImg(reguest);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }

    @RequestMapping("/verifyPermissions")
    public void verifyPermissions() {
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.store.manager.edit," +
                "hdc.sys-dictionary.district.edit," +
                "hdc.sys-dictionary.district-type.edit," +
                "hdc.sys-dictionary.region.edit," +
                "hdc.sys-dictionary.shop-district.edit," +
                "hdc.sys-dictionary.shop-region.edit," +
                "hdc.sys-dictionary.office-district.edit," +
                "hdc.sys-dictionary.office-region.edit," +
                "hdc.sys-dictionary.centa-net-district.edit," +
                "hdc.sys-dictionary.geographical-plate.edit," +
                "hdc.sys-dictionary.geographical-route.edit," +
                "hdc.sys-dictionary.subway-station.edit," +
                "hdc.sys-dictionary.estate.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserDubboService.verifyPermissions(verifyPermissionsRequest);
        System.out.println("返回结果：" + JSON.toJSONString(dataResult.getResult()));
    }

}