package com.centaline.hdc.test.controller;

import com.alibaba.fastjson.JSON;
import com.centaline.hdc.apidubbo.dto.request.HdcAddHouseTypeImgBySurveyRequest;
import com.centaline.hdc.apidubbo.dto.request.HdcAddHouseTypeImgKeyPathRequest;
import com.centaline.hdc.apidubbo.dto.request.HdcHouseTypeImgReguest;
import com.centaline.hdc.apidubbo.dto.request.UpdateBuildingAndFloorByHouseAPlusIdRequest;
import com.centaline.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.centaline.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.centaline.hdc.apidubbo.entity.Constants;
import com.centaline.hdc.apidubbo.impl.IHdcDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.dto.response.aplus.AplusDataResult;
import com.centaline.hdc.entity.dto.response.aplus.NavigationResponse;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.ArrayList;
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
        request.setHouseAPlusId("DE50B721-9AC8-4BA3-A58E-23AD356FFC2F");
        request.setStairType("电梯");
        request.setElectricityType("民电");
        request.setWaterType("民水");
        HdcApiDataResult<Boolean> result = iHdcDubboService.updateBuildingAndFloorByHouseAPlusId(request);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }

    @RequestMapping("/houseTypeImg")
    public void houseTypeImg() {
        HdcHouseTypeImgReguest reguest = new HdcHouseTypeImgReguest();
        reguest.setEstateKeyId("52D33EAB-D5B8-497C-945A-9DA162E67516");
        reguest.setHouseKeyId("25DDBBE8-644C-4F48-874C-057D54443B57");
        HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> result = iHdcDubboService.houseTypeImg(reguest);

        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }
    @RequestMapping("/addHouseTypeImgBySurvey")
    public void addHouseTypeImgBySurvey() {
        HdcAddHouseTypeImgBySurveyRequest reguest = new HdcAddHouseTypeImgBySurveyRequest();
        reguest.setHouseKeyId("9FDC134F-B439-4378-B726-B5284DE073E2");
        List<HdcAddHouseTypeImgKeyPathRequest> keyPathRequest=new ArrayList<>();
        HdcAddHouseTypeImgKeyPathRequest pathRequest=new HdcAddHouseTypeImgKeyPathRequest();
        pathRequest=new HdcAddHouseTypeImgKeyPathRequest();
        pathRequest.setImgPath("http://szstatic.centaline.com.cn/Images/20180116/064238_4fb03d84-1a0f-4b9b-a48b-d9f99024158d.jpg");
        pathRequest.setAPlusHouseTypeImgKeyID("1F42B037-9408-44F3-92CB-024CD5238288");
        keyPathRequest.add(pathRequest);
        reguest.setKeyPaths(keyPathRequest);
        reguest.setRoomNumber(7);
        reguest.setHallNumber(6);
        reguest.setToiletNumber(5);
        reguest.setBalconyNumber(4);
        reguest.setActualArea(new BigDecimal("112"));
        reguest.setBuildingArea(new BigDecimal("222"));
        reguest.setGrade(3);
        reguest.setRoomNo("01D");
        reguest.setUserName("manager");
        reguest.setUserNo("9999");
        HdcApiDataResult<Boolean> result = iHdcDubboService.addHouseTypeImgBySurvey(reguest);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }
    @RequestMapping("/verifyPermissions")
    public void verifyPermissions() {
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.sys-dictionary.district.edit," +
                "hdc.sys-dictionary.district-type.edit," +
                "hdc.sys-dictionary.region.edit," +
                "hdc.sys-dictionary.shop-district.edit," +
                "hdc.sys-dictionary.shop-region.edit," +
                "hdc.sys-dictionary.office-district.edit," +
                "hdc.sys-dictionary.office-region.edit," +
                "hdc.sys-dictionary.centa-net-district.edit," +
                "hdc.sys-dictionary.geographical-plate.edit," +
                "hdc.sys-dictionary.geographical-route.edit," +
                "hdc.sys-dictionary.subway-station.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserDubboService.verifyPermissions(verifyPermissionsRequest);
        System.out.println("返回结果：" + JSON.toJSONString(dataResult.getResult()));
    }

    @RequestMapping("/getCurrentUser")
    public void getCurrentUser() {
        DataResult<AuthorizedUserPo> dataResult = authorizedUserDubboService.getCurrentUser();
        System.out.println("返回结果：" + JSON.toJSONString(dataResult.getResult()));
    }

    @RequestMapping("/loginForAplus")
    public void loginForAplus() {
        AplusDataResult<Boolean> result = iThirdBusinessDubboService.loginForAplus();
        System.out.println("返回结果：" + JSON.toJSONString(result));
    }
}