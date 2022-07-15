package com.hdc.test.controller;

import com.hdc.apidubbo.dto.request.HdcHouseTypeImgReguest;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.hdc.apidubbo.entity.Constants;
import com.hdc.apidubbo.impl.IHdcDubboService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/APlus")
public class APlusController {
    @DubboReference(interfaceClass = IHdcDubboService.class, registry = Constants.DUBBO_HDC)
    private IHdcDubboService iHdcDubboService;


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
}